package syncrelaydatabase;
    
import java.sql.*;
import java.text.*;
import java.util.*;
import java.io.*;
      
import javax.mail.*;  
import javax.mail.internet.*;  
import javax.activation.*;
        
public class SyncRelayDatabase
{
 public static void main(String[] args)
 {
  String SQL = null;    
     
  try
  {     
   //String MySQLURL = "jdbc:mariadb://140.119.34.25:3306/SchoolAffairs?characterEncoding=utf8&useSSL=false";
   String MySQLURL = "jdbc:mariadb://140.119.34.19:3306/SchoolAffairs?characterEncoding=utf8&useSSL=false";
   String MySQLUser = "SchoolAffairsUser";
   String MySQLPassword = "T5K<XPfQ)HnK.d%H";
       
   Connection MySQLCon = DriverManager.getConnection(MySQLURL, MySQLUser, MySQLPassword);
       
   ResultSet MySQLRS;
      
   if(MySQLCon.isClosed()==false)
   {
    System.out.println("MySQL 連線成功......................................."); 
   }
      
   String MSSQLURL = "jdbc:sqlserver://140.119.221.30:1433;databaseName=RUMISDB;user=nccuctld;password=ctldn@@up@ss";
       
   Connection MSSQLCon = DriverManager.getConnection(MSSQLURL);
      
   ResultSet MSSQLRS; 
      
   if(MSSQLCon.isClosed()==false)
   { 
    System.out.println("MSSQL 連線成功......................................."); 
   }
       
   System.out.println("  ");
       
   Statement MSSQLStmt = MSSQLCon.createStatement();
   Statement MySQLStmt = MySQLCon.createStatement();
     
   ArrayList<String> psn_ldap_id = new ArrayList<String>();
   ArrayList<String> psn_nam = new ArrayList<String>();
   ArrayList<String> eml_adr_ldap = new ArrayList<String>();
   ArrayList<String> eml_adr1_psn = new ArrayList<String>();
   ArrayList<String> ut_chi_m = new ArrayList<String>();
   ArrayList<String> sta_num = new ArrayList<String>();
   ArrayList<String> stu_num = new ArrayList<String>();
   ArrayList<String> chi_nam = new ArrayList<String>();
   ArrayList<String> eng_nam = new ArrayList<String>();
   ArrayList<String> eml_adr_stu = new ArrayList<String>();
   ArrayList<String> eml_adr1_stu = new ArrayList<String>();
   ArrayList<String> gde_mid = new ArrayList<String>();
   ArrayList<String> sub_idx = new ArrayList<String>();
   ArrayList<String> category = new ArrayList<String>();
   ArrayList<String> fullname = new ArrayList<String>();
   ArrayList<String> shortname = new ArrayList<String>();
   ArrayList<String> idnumber = new ArrayList<String>();
   ArrayList<String> password = new ArrayList<String>();
   ArrayList<String> teacher1_account = new ArrayList<String>();
   ArrayList<String> ldap_id = new ArrayList<String>();
   ArrayList<String> teacher_name_chi = new ArrayList<String>();
   ArrayList<String> teacher_name_eng = new ArrayList<String>();
   ArrayList<String> teacher_alias = new ArrayList<String>();
   ArrayList<String> teacher1_role = new ArrayList<String>();
   ArrayList<String> summary = new ArrayList<String>();
   ArrayList<String> other_teacher = new ArrayList<String>();
   ArrayList<String> student = new ArrayList<String>();
   ArrayList<String> sub_tim = new ArrayList<String>();
   ArrayList<String> student_tstamp = new ArrayList<String>();
   ArrayList<String> insert_tstamp = new ArrayList<String>();
   ArrayList<String> mrg_tpe = new ArrayList<String>();
   ArrayList<String> mrg_sub = new ArrayList<String>();
   ArrayList<String> upd_source = new ArrayList<String>();
       
   String Data = null;
   String DifficultWord = null;
   String UserFullName = null;
   String SourseStudentIDNumber = null;
   String DBsub_idx = null;
   String DBstudent_tstamp = null;
   String DBinsert_tstamp = null;
   String EnglishName = null;
   String SQLEnglishName = null;
       
   int Course_TotalData = 0;
   int Size = 0;
   int Item = 0;
   int TotalTeacher = 0;
   int TotalStudent = 0;
   int TotalEngNameData = 0;
       
/*  
//=============測試 Table Start================================
     
   SQL = "select sub_idx, category, fullname, shortname, idnumber, password, teacher1_account, ldap_id, ";
   SQL += "teacher_name_chi, teacher_name_eng, teacher_alias, teacher1_role, summary, other_teacher, student, sub_tim, ";
   SQL += "convert(varchar, student_tstamp, 120) as student_tstamp, convert(varchar, insert_tstamp, 120) as insert_tstamp, ";
   SQL += "mrg_tpe, mrg_sub, upd_source ";
   SQL += "from subformoodle_testAP ";
       
   MSSQLRS = MSSQLStmt.executeQuery(SQL);   
   
   while(MSSQLRS.next())
   {
    Data = MSSQLRS.getString("sub_idx");
    sub_idx.add(Data.trim());
      
    Data = MSSQLRS.getString("category");
    Data = Data.trim();
      
    String[] SplitCategoryData = Data.split("'");
      
    Size = SplitCategoryData.length;
       
    if(Size==1)
    {
     Data = SplitCategoryData[0];
    }
    else
    {
     Data = "";
       
     for(int n=0;n<Size;n++)
     {
      if(n==0)
      {
       Data = Data + SplitCategoryData[n];
      }
      else
      {
       char BackslashCh = '\\';
       char ApostropheCh = '\'';
         
       String Backslash = String.valueOf(BackslashCh);
       String Apostrophe = String.valueOf(ApostropheCh);
           
       Data = Data + Backslash + Apostrophe + SplitCategoryData[n];
      } 
     } 
    }
       
    category.add(Data);
       
    Data = MSSQLRS.getString("fullname");
    fullname.add(Data.trim());
      
    Data = MSSQLRS.getString("shortname");
   
    String[] SplitShortnameData = Data.split("'");
      
    Size = SplitShortnameData.length;
       
    if(Size==1)
    {
     Data = SplitShortnameData[0];
    }
    else
    {
     Data = "";
       
     for(int n=0;n<Size;n++)
     {
      if(n==0)
      {
       Data = Data + SplitShortnameData[n];
      }
      else
      {
       char BackslashCh = '\\';
       char ApostropheCh = '\'';
         
       String Backslash = String.valueOf(BackslashCh);
       String Apostrophe = String.valueOf(ApostropheCh);
           
       Data = Data + Backslash + Apostrophe + SplitShortnameData[n];
      } 
     } 
    }
      
    shortname.add(Data.trim());
       
    Data = MSSQLRS.getString("idnumber");
    idnumber.add(Data.trim());
       
    Data = MSSQLRS.getString("password");
    password.add(Data.trim());
       
    Data = MSSQLRS.getString("student_tstamp");
    student_tstamp.add(Data.trim());
       
    Data = MSSQLRS.getString("insert_tstamp");
    insert_tstamp.add(Data.trim());
        
    Data = MSSQLRS.getString("teacher1_account");
        
    if(Data==null || Data.length()==0)
    {
     teacher1_account.add("NULL");
    }
    else
    {
     teacher1_account.add(Data.trim());
    } 
       
    Data = MSSQLRS.getString("ldap_id");
       
    if(Data==null || Data.length()==0)
    {
     ldap_id.add("NULL");
    }
    else
    {
     ldap_id.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("teacher_name_chi");
       
    if(Data==null || Data.length()==0)
    {
     teacher_name_chi.add("NULL");
    }
    else
    {
     teacher_name_chi.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("teacher_name_eng");
      
    if(Data==null || Data.length()==0)
    {
     teacher_name_eng.add("NULL");
    }
    else
    {
     Data = Data.trim();
       
     String[] SplitTeacherNameData = Data.split("'");
        
     Size = SplitTeacherNameData.length;
     Item = SplitTeacherNameData.length - 1;
         
     for(int n=0;n<Size;n++)
     {
      if(n==Item || n==0)
      {
       Data = SplitTeacherNameData[n];
      }
      else
      {
       Data = Data + SplitTeacherNameData[n] + "\\'";
      } 
     }
        
     teacher_name_eng.add(Data);
    }
       
    Data = MSSQLRS.getString("teacher_alias");
    if(Data==null || Data.length()==0)
    {
     teacher_alias.add("NULL");
    }
    else
    {
     Data = Data.trim();
        
     String[] TeacherAlias = Data.split("'");
         
     Size = TeacherAlias.length;
     Item = TeacherAlias.length - 1;
         
     Data  = "";
     
     for(int n=0;n<Size;n++)
     {
      if(n==Item)
      {
       Data =  Data + TeacherAlias[n];
      }
      else
      {
       Data = Data + TeacherAlias[n] + "\\'";
      } 
     }
         
     teacher_alias.add(Data);
    }
       
    Data = MSSQLRS.getString("teacher1_role");
    if(Data==null || Data.length()==0)
    {
     teacher1_role.add("NULL");
    }
    else
    {
     teacher1_role.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("summary");
    if(Data==null || Data.length()==0)
    {
     summary.add("NULL");
    }
    else
    {
     Data = Data.trim();
        
     String[] SplitSummaryData = Data.split("'");
       
     Size = SplitSummaryData.length;
     Item = SplitSummaryData.length - 1 ;
        
     for(int n=0;n<Size;n++)
     {
      if (n==Item || n==0)
      {
       Data = SplitSummaryData[n];
      }
      else
      {
       Data = Data + SplitSummaryData[n] + "''";
      } 
     } 
       
     summary.add(Data);
    } 
       
    Data = MSSQLRS.getString("other_teacher");
    if(Data==null || Data.length()==0)
    {
     other_teacher.add("NULL");
    }
    else
    {
     other_teacher.add(Data.trim());
    } 
       
    Data = MSSQLRS.getString("student");
    if(Data==null || Data.length()==0)
    {
     student.add("NULL");
    }
    else
    {
     student.add(Data.trim());
    } 
       
    Data = MSSQLRS.getString("sub_tim");
    if(Data==null || Data.length()==0)
    {
     sub_tim.add("NULL");
    }
    else
    {
     sub_tim.add(Data.trim());
    }
        
    Data = MSSQLRS.getString("student_tstamp");
    if(Data==null || Data.length()==0)
    {
     student_tstamp.add("NULL");
    }
    else
    {
     student_tstamp.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("insert_tstamp");
    if(Data==null || Data.length()==0)
    {
     insert_tstamp.add("NULL");
    }
    else
    {
     insert_tstamp.add(Data.trim());
    }
      
    Data = MSSQLRS.getString("mrg_tpe");
    if(Data==null || Data.length()==0)
    {
     mrg_tpe.add("NULL");
    }
    else
    {
     mrg_tpe.add(Data.trim());
    } 
       
    Data = MSSQLRS.getString("mrg_sub");
    if (Data==null || Data.length()==0)
    {
     mrg_sub.add("NULL");
    }
    else
    {
     mrg_sub.add(Data.trim());
    }
        
    Data = MSSQLRS.getString("upd_source");
    if(Data==null || Data.length()==0)
    {
     upd_source.add("NULL");
     continue;
    }
       
    upd_source.add(Data.trim());
   }
      
   Course_TotalData = sub_idx.size();
     
   SQL = "truncate table subformoodle_testAP ";
      
   MySQLStmt.executeUpdate(SQL);
     
   for(int i=0;i<Course_TotalData;i++)
   {
    SQL = "insert into subformoodle_testAP ";
    SQL += "(sub_idx , category, fullname, shortname, idnumber, password, teacher1_account, ldap_id, ";
    SQL += "teacher_name_chi, teacher_name_eng, teacher_alias, teacher1_role, summary, other_teacher, student, ";
    SQL += "sub_tim, student_tstamp, insert_tstamp, mrg_tpe, mrg_sub, upd_source) ";
    SQL += "values ";
    SQL += "('" + sub_idx.get(i) + "', '" + category.get(i) + "', '" + fullname.get(i) + "', '" + shortname.get(i) + "', '";
    SQL += idnumber.get(i).trim() + "', '" + password.get(i) + "', ";
        
    Data = teacher1_account.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    } 
    else
    {
     SQL += "'" + Data + "' , ";
    }
       
    Data = ldap_id.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    } 
    else
    {
     SQL += "'" + Data + "' , ";
    } 
        
    Data = teacher_name_chi.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    } 
      
    Data = teacher_name_eng.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = teacher_alias.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
     
    Data = teacher1_role.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = summary.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = other_teacher.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = student.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = sub_tim.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = student_tstamp.get(i);
    SQL += "'" + Data + "' , ";
      
    Data = insert_tstamp.get(i);
    SQL += "'" + Data + "' , ";
      
    Data = mrg_tpe.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = mrg_sub.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = upd_source.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data;
    }
    else
    {
     SQL += "'" + Data + "'";
    }
      
    SQL += ")";
      
    MySQLStmt.executeUpdate(SQL);
       
    System.out.println("Write subformoodle_testAP Data From MSSQL to MarirDB......................................");
   }
   
   sub_idx.clear();
   category.clear();
   fullname.clear();
   shortname.clear();
   idnumber.clear();
   password.clear();
   teacher1_account.clear();
   ldap_id.clear();
   teacher_name_chi.clear();
   teacher_name_eng.clear();
   teacher_alias.clear();
   teacher1_role.clear();
   summary.clear();
   other_teacher.clear();
   student.clear();
   sub_tim.clear();
   student_tstamp.clear();
   insert_tstamp.clear();
   mrg_tpe.clear();
   mrg_sub.clear();
   upd_source.clear();
   
//=============測試 Table End==================================
*/

//=============subformoodle Start================================
      
   SQL = "select sub_idx, category, fullname, shortname, idnumber, password, teacher1_account, ldap_id, ";
   SQL += "teacher_name_chi, teacher_name_eng, teacher_alias, teacher1_role, summary, other_teacher, student, sub_tim, ";
   SQL += "convert(varchar, student_tstamp, 120) as student_tstamp, convert(varchar, insert_tstamp, 120) as insert_tstamp, ";
   SQL += "mrg_tpe, mrg_sub, upd_source ";
   SQL += "from subformoodle ";
       
   MSSQLRS = MSSQLStmt.executeQuery(SQL);   
   
   while(MSSQLRS.next())
   {
    Data = MSSQLRS.getString("sub_idx");
    sub_idx.add(Data.trim());
      
    Data = MSSQLRS.getString("category");
    Data = Data.trim();
      
    String[] SplitCategoryData = Data.split("'");
      
    Size = SplitCategoryData.length;
       
    if(Size==1)
    {
     Data = SplitCategoryData[0];
    }
    else
    {
     Data = "";
       
     for(int n=0;n<Size;n++)
     {
      if(n==0)
      {
       Data = Data + SplitCategoryData[n];
      }
      else
      {
       char BackslashCh = '\\';
       char ApostropheCh = '\'';
         
       String Backslash = String.valueOf(BackslashCh);
       String Apostrophe = String.valueOf(ApostropheCh);
           
       Data = Data + Backslash + Apostrophe + SplitCategoryData[n];
      } 
     } 
    }
       
    category.add(Data);
       
    Data = MSSQLRS.getString("fullname");
    fullname.add(Data.trim());
      
    Data = MSSQLRS.getString("shortname");
   
    String[] SplitShortnameData = Data.split("'");
      
    Size = SplitShortnameData.length;
       
    if(Size==1)
    {
     Data = SplitShortnameData[0];
    }
    else
    {
     Data = "";
       
     for(int n=0;n<Size;n++)
     {
      if(n==0)
      {
       Data = Data + SplitShortnameData[n];
      }
      else
      {
       char BackslashCh = '\\';
       char ApostropheCh = '\'';
         
       String Backslash = String.valueOf(BackslashCh);
       String Apostrophe = String.valueOf(ApostropheCh);
           
       Data = Data + Backslash + Apostrophe + SplitShortnameData[n];
      } 
     } 
    }
      
    shortname.add(Data.trim());
       
    Data = MSSQLRS.getString("idnumber");
    idnumber.add(Data.trim());
       
    Data = MSSQLRS.getString("password");
    password.add(Data.trim());
       
    Data = MSSQLRS.getString("student_tstamp");
    student_tstamp.add(Data.trim());
       
    Data = MSSQLRS.getString("insert_tstamp");
    insert_tstamp.add(Data.trim());
        
    Data = MSSQLRS.getString("teacher1_account");
        
    if(Data==null || Data.length()==0)
    {
     teacher1_account.add("NULL");
    }
    else
    {
     teacher1_account.add(Data.trim());
    } 
       
    Data = MSSQLRS.getString("ldap_id");
       
    if(Data==null || Data.length()==0)
    {
     ldap_id.add("NULL");
    }
    else
    {
     ldap_id.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("teacher_name_chi");
       
    if(Data==null || Data.length()==0)
    {
     teacher_name_chi.add("NULL");
    }
    else
    {
     teacher_name_chi.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("teacher_name_eng");
      
    if(Data==null || Data.length()==0)
    {
     teacher_name_eng.add("NULL");
    }
    else
    {
     Data = Data.trim();
       
     String[] SplitTeacherNameData = Data.split("'");
        
     Size = SplitTeacherNameData.length;
     Item = SplitTeacherNameData.length - 1;
         
     for(int n=0;n<Size;n++)
     {
      if(n==Item || n==0)
      {
       Data = SplitTeacherNameData[n];
      }
      else
      {
       Data = Data + SplitTeacherNameData[n] + "\\'";
      } 
     }
        
     teacher_name_eng.add(Data);
    }
       
    Data = MSSQLRS.getString("teacher_alias");
    if(Data==null || Data.length()==0)
    {
     teacher_alias.add("NULL");
    }
    else
    {
     Data = Data.trim();
        
     String[] TeacherAlias = Data.split("'");
         
     Size = TeacherAlias.length;
     Item = TeacherAlias.length - 1;
         
     Data  = "";
     
     for(int n=0;n<Size;n++)
     {
      if(n==Item)
      {
       Data =  Data + TeacherAlias[n];
      }
      else
      {
       Data = Data + TeacherAlias[n] + "\\'";
      } 
     }
         
     teacher_alias.add(Data);
    }
       
    Data = MSSQLRS.getString("teacher1_role");
    if(Data==null || Data.length()==0)
    {
     teacher1_role.add("NULL");
    }
    else
    {
     teacher1_role.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("summary");
    if(Data==null || Data.length()==0)
    {
     summary.add("NULL");
    }
    else
    {
     Data = Data.trim();
        
     String[] SplitSummaryData = Data.split("'");
       
     Size = SplitSummaryData.length;
     Item = SplitSummaryData.length - 1 ;
        
     for(int n=0;n<Size;n++)
     {
      if (n==Item || n==0)
      {
       Data = SplitSummaryData[n];
      }
      else
      {
       Data = Data + SplitSummaryData[n] + "''";
      } 
     } 
       
     summary.add(Data);
    } 
       
    Data = MSSQLRS.getString("other_teacher");
    if(Data==null || Data.length()==0)
    {
     other_teacher.add("NULL");
    }
    else
    {
     other_teacher.add(Data.trim());
    } 
       
    Data = MSSQLRS.getString("student");
    if(Data==null || Data.length()==0)
    {
     student.add("NULL");
    }
    else
    {
     student.add(Data.trim());
    } 
       
    Data = MSSQLRS.getString("sub_tim");
    if(Data==null || Data.length()==0)
    {
     sub_tim.add("NULL");
    }
    else
    {
     sub_tim.add(Data.trim());
    }
        
    Data = MSSQLRS.getString("student_tstamp");
    if(Data==null || Data.length()==0)
    {
     student_tstamp.add("NULL");
    }
    else
    {
     student_tstamp.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("insert_tstamp");
    if(Data==null || Data.length()==0)
    {
     insert_tstamp.add("NULL");
    }
    else
    {
     insert_tstamp.add(Data.trim());
    }
      
    Data = MSSQLRS.getString("mrg_tpe");
    if(Data==null || Data.length()==0)
    {
     mrg_tpe.add("NULL");
    }
    else
    {
     mrg_tpe.add(Data.trim());
    } 
       
    Data = MSSQLRS.getString("mrg_sub");
    if (Data==null || Data.length()==0)
    {
     mrg_sub.add("NULL");
    }
    else
    {
     mrg_sub.add(Data.trim());
    }
        
    Data = MSSQLRS.getString("upd_source");
    if(Data==null || Data.length()==0)
    {
     upd_source.add("NULL");
     continue;
    }
       
    upd_source.add(Data.trim());
   }
      
   Course_TotalData = sub_idx.size();
     
   SQL = "truncate table subformoodle ";
      
   MySQLStmt.executeUpdate(SQL);
     
   for(int i=0;i<Course_TotalData;i++)
   {
    SQL = "insert into subformoodle ";
    SQL += "(sub_idx , category, fullname, shortname, idnumber, password, teacher1_account, ldap_id, ";
    SQL += "teacher_name_chi, teacher_name_eng, teacher_alias, teacher1_role, summary, other_teacher, student, ";
    SQL += "sub_tim, student_tstamp, insert_tstamp, mrg_tpe, mrg_sub, upd_source) ";
    SQL += "values ";
    SQL += "('" + sub_idx.get(i) + "', '" + category.get(i) + "', '" + fullname.get(i) + "', '" + shortname.get(i) + "', '";
    SQL += idnumber.get(i).trim() + "', '" + password.get(i) + "', ";
        
    Data = teacher1_account.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    } 
    else
    {
     SQL += "'" + Data + "' , ";
    }
       
    Data = ldap_id.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    } 
    else
    {
     SQL += "'" + Data + "' , ";
    } 
        
    Data = teacher_name_chi.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    } 
      
    Data = teacher_name_eng.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = teacher_alias.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
     
    Data = teacher1_role.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = summary.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = other_teacher.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = student.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = sub_tim.get(i);
    SQL += "'" + Data + "' , ";
      
    Data = student_tstamp.get(i);
    SQL += "'" + Data + "' , ";
      
    Data = insert_tstamp.get(i);
    SQL += "'" + Data + "' , ";
      
    Data = mrg_tpe.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = mrg_sub.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data + " , ";
    }
    else
    {
     SQL += "'" + Data + "' , ";
    }
      
    Data = upd_source.get(i);
    if(Data.equals("NULL")==true)
    {
     SQL += Data;
    }
    else
    {
     SQL += "'" + Data + "'";
    }
      
    SQL += ")";
      
    MySQLStmt.executeUpdate(SQL);
       
    
    System.out.println("Write subformoodle Data From MSSQL to MarirDB......................................");
   }
       
//=============subformoodle End==================================
      
//=============painfoformoodle Start=============================
      
   SQL = "select ldap_id, psn_nam, eml_adr_ldap, eml_adr1, ut_chi_m, sta_num ";
   SQL += "from painfoformoodle ";
     
   MSSQLRS = MSSQLStmt.executeQuery(SQL);
     
   while(MSSQLRS.next())
   {
    psn_ldap_id.add(MSSQLRS.getString("ldap_id").trim());
    psn_nam.add(MSSQLRS.getString("psn_nam").trim());
    eml_adr_ldap.add(MSSQLRS.getString("eml_adr_ldap").trim());
    Data = MSSQLRS.getString("eml_adr1");
       
    if(Data==null || Data.length()==0)
    {
     eml_adr1_psn.add("NULL");
    }
    else
    {
     eml_adr1_psn.add(MSSQLRS.getString("eml_adr1").trim());
    }
       
    ut_chi_m.add(MSSQLRS.getString("ut_chi_m").trim());
    sta_num.add(MSSQLRS.getString("sta_num").trim());
   }
      
   TotalTeacher = psn_ldap_id.size();
      
   SQL = "truncate table painfoformoodle ";
      
   MySQLStmt.executeUpdate(SQL);
       
   for (int i=0;i<TotalTeacher;i++)
   {
    SQL = "insert into painfoformoodle ";
    SQL += "(ldap_id, psn_nam, eml_adr_ldap, eml_adr1, ut_chi_m, sta_num) ";
    SQL += "values ";
    SQL += "('" + psn_ldap_id.get(i) + "', '" + psn_nam.get(i) + "', ";
    SQL += "'" + eml_adr_ldap.get(i) + "', '" + eml_adr1_psn.get(i) + "', ";
    SQL += "'" + ut_chi_m.get(i) + "', '" +  sta_num.get(i)   +  "') ";
       
    MySQLStmt.executeUpdate(SQL);
       
    System.out.println("Write painfoformoodle Data From MSSQL to MarirDB......................................");
   }
       
//=============painfoformoodle End===============================   
      
//=============stuinfoformoodle Start============================
      
   SQL = "select stu_num, chi_nam, eng_nam, eml_adr_stu, eml_adr1, gde_mid ";
   SQL += "from stuinfoformoodle ";
      
   MSSQLRS = MSSQLStmt.executeQuery(SQL);
      
   while(MSSQLRS.next())
   {
    stu_num.add(MSSQLRS.getString("stu_num").trim());
    chi_nam.add(MSSQLRS.getString("chi_nam").trim());
    eml_adr_stu.add(MSSQLRS.getString("eml_adr_stu").trim());
       
    Data = MSSQLRS.getString("eng_nam");
    
    if(Data==null || Data.length()==0)
    {
     eng_nam.add("NULL");
    }
    else
    {
     EnglishName = Data.trim();
     
     String[] EngName = EnglishName.split("'");
     
     TotalEngNameData = EngName.length;
     
     SQLEnglishName = "";
     
     for(int j=0;j<TotalEngNameData;j++)
     {
      Item = j + 1;
      
      if(Item==1)
      {
       SQLEnglishName = SQLEnglishName + EngName[j];  
      }
      else
      {
       SQLEnglishName = SQLEnglishName + "\\'" + EngName[j];
      }
              
     }
        
     eng_nam.add(SQLEnglishName);
    }
      
    Data = MSSQLRS.getString("eml_adr1");
       
    if(Data==null || Data.length()==0)
    {
     eml_adr1_stu.add("NULL");
    }
    else
    {
     eml_adr1_stu.add(Data.trim());
    }
       
    Data = MSSQLRS.getString("gde_mid");
       
    if(Data==null || Data.length()==0)
    {
     gde_mid.add("NULL");
    }
    else
    {
     gde_mid.add(Data.trim());
    }
   }
       
   TotalStudent = stu_num.size();
      
   SQL = "truncate table stuinfoformoodle ";
      
   MySQLStmt.executeUpdate(SQL);
      
   for(int i=0;i<TotalStudent;i++)
   {
    SourseStudentIDNumber = stu_num.get(i);
       
    switch(SourseStudentIDNumber)
    {
     case "110101045":
       DifficultWord = "\ud852\udda4";
       UserFullName = "張" + DifficultWord + "鈞";
       chi_nam.set(i, UserFullName);
     break;
     case "110104031":
       DifficultWord = "\u85ae";
       UserFullName = DifficultWord + "田匠未";
       chi_nam.set(i, UserFullName);
     break;
     case "111257032":
       UserFullName =  "劉子瑜";
       chi_nam.set(i, UserFullName);
     break;
     case "111207313":
       DifficultWord = "\ud844\udf7c";
       UserFullName = DifficultWord + "盈盈";
       chi_nam.set(i, UserFullName);
     break;
     case "111208032":
       DifficultWord = "\ud84c\udc4e";
       UserFullName = "廖" + DifficultWord + "凱";
       chi_nam.set(i, UserFullName);
     break;
     case "111652017":
       DifficultWord = "\u3762";
       UserFullName =  "林歆" + DifficultWord;
       chi_nam.set(i, UserFullName);
     break;
     case "111752004":
       DifficultWord = "\u4e54";
       UserFullName = "鄭" + DifficultWord + "吟";
       chi_nam.set(i, UserFullName);
     break;
     case "111921059":
       DifficultWord = "\u36a5";
       UserFullName =  "許程" + DifficultWord;
       chi_nam.set(i, UserFullName);
     break;
    }
        
    SQL = "insert into stuinfoformoodle ";
    SQL += "(stu_num, chi_nam, eng_nam, eml_adr_stu, eml_adr1, gde_mid) ";
    SQL += "values ";
    SQL += "('" + stu_num.get(i) + "', '" + chi_nam.get(i) + "', '" + eng_nam.get(i) + "', ";
    SQL += "'" + eml_adr_stu.get(i) + "', '" + eml_adr1_stu.get(i) + "', '" + gde_mid.get(i) + "') ";
        
    System.out.println("Write stuinfoformoodle Data From MSSQL to MarirDB......................................");
        
    MySQLStmt.executeUpdate(SQL);
     
   }
       
 //=============stuinfoformoodle End==============================
      
/*
//===================update subformoodle_testAP timestamp Start==========================
    
   sub_idx.clear();
   student_tstamp.clear();
   insert_tstamp.clear();
    
   SQL = "select sub_idx, ";
   SQL += "convert(varchar, student_tstamp, 120) as student_tstamp, convert(varchar, insert_tstamp, 120) as insert_tstamp ";
   SQL += "from subformoodle_testAP ";
   
   MSSQLRS = MSSQLStmt.executeQuery(SQL);
   
   while(MSSQLRS.next())   
   {
    sub_idx.add(MSSQLRS.getString("sub_idx")); 
    student_tstamp.add(MSSQLRS.getString("student_tstamp"));
    insert_tstamp.add(MSSQLRS.getString("insert_tstamp"));
   }   
      
   Course_TotalData = sub_idx.size();
      
   for(int i=0;i<Course_TotalData;i++)
   {
    DBsub_idx = sub_idx.get(i);
    DBstudent_tstamp = student_tstamp.get(i);
    DBinsert_tstamp = insert_tstamp.get(i);
       
    SQL = "update subformoodle_testAP ";
    SQL += "set student_tstamp = '" + DBstudent_tstamp + "', insert_tstamp = '" + DBinsert_tstamp + "' ";
    SQL += "where sub_idx = '" + DBsub_idx + "'  ";
    
    MySQLStmt.executeUpdate(SQL);
   
    System.out.println("update subformoodle_testAP timestamp........................");
   }   

 //===================update subformoodle_testAP timestamp End=============================
*/
        
   
//===================update subformoodle timestamp Start==========================
     
   sub_idx.clear();
   student_tstamp.clear();
   insert_tstamp.clear();
      
   SQL = "select sub_idx, ";
   SQL += "convert(varchar, student_tstamp, 120) as student_tstamp, convert(varchar, insert_tstamp, 120) as insert_tstamp ";
   SQL += "from subformoodle ";
      
   MSSQLRS = MSSQLStmt.executeQuery(SQL);
       
   while(MSSQLRS.next())   
   {
    sub_idx.add(MSSQLRS.getString("sub_idx")); 
    student_tstamp.add(MSSQLRS.getString("student_tstamp"));
    insert_tstamp.add(MSSQLRS.getString("insert_tstamp"));
   }   
       
   Course_TotalData = sub_idx.size();
       
   for(int i=0;i<Course_TotalData;i++)
   {
    DBsub_idx = sub_idx.get(i);
    DBstudent_tstamp = student_tstamp.get(i);
    DBinsert_tstamp = insert_tstamp.get(i);
       
    SQL = "update subformoodle ";
    SQL += "set student_tstamp = '" + DBstudent_tstamp + "', insert_tstamp = '" + DBinsert_tstamp + "' ";
    SQL += "where sub_idx = '" + DBsub_idx + "'  ";
         
    MySQLStmt.executeUpdate(SQL);
     
    System.out.println("update subformoodle timestamp........................");
   }   

//===================update subformoodle timestamp End============================
 

   System.out.println("  ");
       
   MySQLCon.close();
   MSSQLCon.close();
  }
  catch(Exception e)
  {
   try
   {
    String MailFromName = null;
    String MailFromAddress = null;
    String MailTo = null;
    String MailSubject = null;
    String MailContent = null;
       
    java.util.Date date = new java.util.Date();
     
    SimpleDateFormat SDFileName = new SimpleDateFormat("yyyyMMdd_HHmmss");
       
    String LogFileName = "SyncDBerr_" + SDFileName.format(date) + ".log";
    String FullFileName = "/var/moodlelog/SyncDBlog/" + LogFileName;
    
    String LogMessage = null;
    
    FileOutputStream fos = new FileOutputStream(FullFileName);
     
    OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
     
    BufferedWriter bufw = new BufferedWriter(osw);
       
    StringWriter errors = new StringWriter();
    e.printStackTrace(new PrintWriter(errors));
     
    LogMessage = errors.toString();    
    
    bufw.write(LogMessage);
    bufw.newLine();
       
    bufw.flush();
    
    bufw.write("");
    bufw.newLine();

    bufw.write(SQL);
    bufw.newLine();
    
    bufw.close();

    System.out.println(e);

    MailContent = LogMessage + "\r\n\r\n\r\n\r\n\r\n\r\n" + SQL;
    
    MailFromName = "國立政治大學 NCCU Moodle 數位教學平台";
    MailFromAddress = "moodle@nccu.edu.tw";
    MailTo = "stevenfu@nccu.edu.tw";
    MailSubject = "中繼資料庫抄寫錯誤通知";
    
    Properties props = new Properties();
    props.put("mail.smtp.host", "nccu.edu.tw");
          
    Session session = Session.getDefaultInstance(props);
         
    MimeMessage message = new MimeMessage(session);
       
    message.setFrom(new InternetAddress(MailFromAddress, MailFromName));
         
    message.setRecipient(Message.RecipientType.TO, new InternetAddress(MailTo));
    message.setSubject(MailSubject, "UTF-8");
    message.setSentDate(new java.util.Date());
        
    BodyPart messageBodyPart = new MimeBodyPart(); 
    messageBodyPart.setText(MailContent);
     
    MimeBodyPart attachmentPart = new MimeBodyPart();
    attachmentPart.attachFile(new File(FullFileName));
       
    Multipart multipart = new MimeMultipart();
    multipart.addBodyPart(messageBodyPart);
    multipart.addBodyPart(attachmentPart);
       
    message.setContent(multipart);
         
    Transport.send(message);
       
    System.out.println("寄信成功！");
   }
   catch (Exception ex)
   {
    System.out.println(ex);   
   } 
  } 
 }
}
