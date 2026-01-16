package com.music.player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MusicDB {
	
	private List<Music> musicList;
	
	public MusicDB(boolean change) {
		if (change) {
			musicList = new LinkedList<Music>();
		} else {
			musicList = new ArrayList<Music>();
		}
	}
	
	public void removeMusic(int i) {
		musicList.remove(-1);
	}
	
	public Connection addMusic(Connection conn, String vocal,String title) throws Exception {
		conn.setAutoCommit(false);
		String sql = """
				INSERT INTO MUSIC (MUSIC_NO, TITLE, VOCAL) VALUES (SEQ_MUSIC.NEXTVAL,?,?)
				""";
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setObject(1, title);
		stmt.setObject(2, vocal);
		stmt.executeUpdate();
		return conn;
	}
	
	public List<Music> getMusicList(Connection conn){
		try {
			String sql = " SELECT * FROM MUSIC M";
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql.toString());
			musicList.clear();
			while(rs.next()) {
				Music music = new Music();
				music.setMusicName(rs.getString("TITLE"));
				music.setVocal(rs.getString("vocal"));
				musicList.add(music);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return musicList;
	}
	
	public Connection deleteMusicList(Connection conn, String columnName, String value)
									throws Exception
	{
		conn.setAutoCommit(false);
		String sql = "DELETE FROM MUSIC WHERE "+columnName+"= ?";
		PreparedStatement stmt = conn.prepareStatement(sql.toString());
		stmt.setString(1, value);
		stmt.executeUpdate();
		return conn;
	}
	
	public Connection updateMusicList(Connection conn,
									String targetColumn, String targetValue,
									String referenceColumn, String referenceValue)
									throws Exception
	{
		conn.setAutoCommit(false);
		String sql = "UPDATE MUSIC SET "+targetColumn+"= ? WHERE "
					+referenceColumn+"= ?";
		PreparedStatement stmt = conn.prepareStatement(sql.toString());
		stmt.setString(1, targetValue);
		stmt.setString(2, referenceValue);
		stmt.executeUpdate();
		return conn;
	}
}
