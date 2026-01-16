package com.music.player;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import com.music.jdbc.OracleConnection;

public class PlayerInterface {
	
	private Connection conn;
	private Scanner scanner;
	private MusicDB musicDB;
	
	public PlayerInterface() {
		this.conn = OracleConnection.getConnection();
		this.scanner = new Scanner(System.in);
		this.musicDB = new MusicDB(false);
	}
	
	public void start() {
		while(true) {
			System.out.println("1. 노래 등록");
			System.out.println("2. 노래 목록");
			System.out.println("3. 노래 수정");
			System.out.println("4. 노래 삭제");
			String menu = scanner.nextLine();
			if ("1".equals(menu)) {
				addMusic();
			}
			else if ("2".equals(menu)) {
				showMusic();
			}
			else if ("3".equals(menu)) {
				updateMusic();
			}
			else if ("4".equals(menu)) {
				deleteMusic();
			}
		}
	}
	
	void addMusic() {
		System.out.println("가수 이름 입력");
		String vocal = scanner.nextLine();
		System.out.println("노래 이름 입력");
		String musicName = scanner.nextLine();
		try {
			conn = musicDB.addMusic(conn, vocal, musicName);
			System.out.println("등록하시겠습니까? (y/n)");
			String enroll = scanner.nextLine();
			if ("y".equals(enroll)) {
				conn.commit();
				showMusic();
			}
			else {
				conn.rollback();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	void showMusic() {
		List<Music> musicList = musicDB.getMusicList(conn);
		for( Music s:musicList) {
			System.out.printf("가수이름 %s 노래이름 %s \n",s.getVocal(), s.getMusicName());
		}
	}
	
	void updateMusic(){
		System.out.println("변경할 데이터의 컬럼");
		String targetColumn = scanner.nextLine();
		System.out.println("변경할 데이터의 값");
		String targetValue = scanner.nextLine();
		System.out.println("참조할 데이터의 컬럼");
		String referenceColumn = scanner.nextLine();
		System.out.println("참조할 데이터의 값");
		String referenceValue = scanner.nextLine();
		try {
			conn = musicDB.updateMusicList(conn,targetColumn,targetValue,
											referenceColumn,referenceValue);
			System.out.println("수정하시겠습니까? (y/n)");
			String enroll = scanner.nextLine();
			if ("y".equals(enroll)) {
				conn.commit();
				System.out.println("수정되었습니다.");
			}
			else {
				conn.rollback();
				System.out.println("수정되지 않았습니다.");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		showMusic();
		
	}
	
	void deleteMusic(){
		System.out.println("삭제할 때 참조할 컬럼");
		String columnName = scanner.nextLine();
		System.out.println("삭제할 때 참조할 값");
		String value = scanner.nextLine();
		try {
			conn = musicDB.deleteMusicList(conn,columnName,value);
			System.out.println("삭제하시겠습니까? (y/n)");
			String enroll = scanner.nextLine();
			if ("y".equals(enroll)) {
				conn.commit();
				System.out.println("삭제되었습니다.");
			}
			else {
				conn.rollback();
				System.out.println("삭제되지 않았습니다.");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		showMusic();
	}
}
