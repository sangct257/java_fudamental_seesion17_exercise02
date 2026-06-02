package org.example.dao;

import org.example.db.DBUtility;
import org.example.entity.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManagement {
    public boolean addTask(String taskName, String status){
        boolean flag = false;
        Connection con;
        CallableStatement cstmt = null;
        con = DBUtility.openConnection();
        try {
            cstmt = con.prepareCall("call proc_add_task(?,?)");
            cstmt.setString(1,taskName);
            cstmt.setString(2,status);
            cstmt.execute();
            flag = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(null,cstmt,con);
        }
        return flag;
    }

    public List<Task> listTasks(){
        List<Task> list = new ArrayList<>();
        Connection con;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        con = DBUtility.openConnection();
        try {
            con.setAutoCommit(false);
            cstmt = con.prepareCall("call proc_list_tasks(?)");
            cstmt.registerOutParameter(1, Types.REF_CURSOR);
            cstmt.execute();

            rs = (ResultSet) cstmt.getObject(1);
            while (rs.next()){
                Task task = new Task();
                task.setId(rs.getInt("id"));
                task.setTaskName(rs.getString("task_name"));
                task.setStatus(rs.getString("status"));

                list.add(task);
            }

            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null){
                    con.rollback();
                }
            } catch (SQLException ex){
                ex.printStackTrace();
            }
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(rs,cstmt,con);
        }
        return list;
    }

    public boolean updateTaskStatus(int taskId, String status){
        boolean flag = false;
        Connection con;
        CallableStatement cstmt = null;
        con = DBUtility.openConnection();
        try {
            cstmt = con.prepareCall("call pro_update_task_status(?,?)");
            cstmt.setInt(1,taskId);
            cstmt.setString(2,status);
            cstmt.execute();
            flag = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(null,cstmt,con);
        }
        return flag;
    }

    public boolean deleteTask(int taskId){
        boolean flag = false;
        Connection con;
        CallableStatement cstmt = null;
        con = DBUtility.openConnection();
        try {
            cstmt = con.prepareCall("call proc_delete_task(?)");
            cstmt.setInt(1,taskId);
            cstmt.execute();
            flag = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(null,cstmt,con);
        }
        return flag;
    }

    public List<Task> searchTaskByName(String taskName){
        List<Task> list = new ArrayList<>();
        Connection con;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        con = DBUtility.openConnection();
        try {
            con.setAutoCommit(false);
            cstmt = con.prepareCall("call proc_search_task_by_name(?,?)");
            cstmt.setString(1,"%"+taskName+"%");
            cstmt.registerOutParameter(2,Types.REF_CURSOR);
            cstmt.execute();
            rs = (ResultSet) cstmt.getObject(2);
            while (rs.next()){
                Task task = new Task();
                task.setId(rs.getInt("id"));
                task.setTaskName(rs.getString("task_name"));
                task.setStatus(rs.getString("status"));

                list.add(task);
            }
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null){
                    con.rollback();
                }
            } catch (SQLException ex){
                ex.printStackTrace();
            }
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(rs,cstmt,con);
        }
        return list;
    }

    public Map<String,Integer> taskStatistics(){
        Map<String, Integer> map = new HashMap<>();
        Connection con;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        con = DBUtility.openConnection();
        try {
            con.setAutoCommit(false);
            cstmt = con.prepareCall("call proc_task_statistics(?)");
            cstmt.registerOutParameter(1,Types.REF_CURSOR);
            cstmt.execute();
            rs = (ResultSet) cstmt.getObject(1);
            while (rs.next()){
                String status = rs.getString("status");
                int total = rs.getInt("total");
                map.put(status,total);
            }
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null){
                    con.rollback();
                }
            } catch (SQLException ex){
                ex.printStackTrace();
            }
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(rs,cstmt,con);
        }
        return map;
    }
}
