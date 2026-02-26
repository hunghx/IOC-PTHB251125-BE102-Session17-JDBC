package re.edu.config;



import java.sql.*;

public class ConnectionDB {
    // các thành phần
    private static final String DRIVER = "org.postgresql.Driver";
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "123456$";
    // Đóng và mở kết nối
    public static Connection getConnection(){
        // khai báo Driver
        try {
            Class.forName(DRIVER);
            // Mở kết nối
            return DriverManager.getConnection(URL,USERNAME,PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void closeConnection(Connection conn){
        if (conn != null){
            try {
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        // test
        Connection conn = getConnection();

        System.out.println("Conn : "+ conn);
        System.out.println("status : "+conn.isClosed());
        // Thực thi sql
//        String sql = """
//                create table Student(
//                    id serial primary key,
//                    name varchar(50) not null,
//                    birthday date,
//                    sex bit
//                )
//                """;
//        Statement stm = conn.createStatement();
//        String sql = "INSERT INTO STUDENT(name,birthday,sex) values(?,?,?)";
        String name  = "Nguyễn Văn C";
        Date date = new Date(new java.util.Date().getTime()); // giả sử ngày hiện tại
        int sex = 0;

        // call procedure
        String proc = "call count_student(?)";

        // thực thi
        try {
//            boolean status = stm.execute(sql);
//            System.out.println("status sql : "+status);
//            PreparedStatement pre = conn.prepareStatement(sql);
            CallableStatement call = conn.prepareCall("SELECT * from Student");
            // truyền tham số nếu co
//            call.setString(1, name);
//            call.setDate(2, date);
//            call.setInt(3, sex);

            // Đăng kí tham số out nếu có
//            call.registerOutParameter(1,Types.INTEGER);


            // thực thi câu lệnh : excute (thực thi chung và trả về boolean), excuteQuery(thực thi select và trả về tập ResultSet)
            // excuteUpdate(thực thi các câu DML trừ SELECT và trả về số bản ghi bị thay đổi trong DB)
//            int count = call.executeUpdate();

            boolean status = call.execute();
            // lấy ra tham số out
//            int total = call.getInt(1);
//            System.out.println("Số lượng sinh vin : "+ total);
//            System.out.println("Ban vừa thêm "+ count + " bản ghi vào bảng student");

            // Xử lý kết quả của select (ResultSet)
            ResultSet rs = call.executeQuery();

            // xử lý
            while(rs.next()){
                // đọc được bản ghi
                // in ra thông tin sinh viên
                System.out.println("---------------------------------");
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Date : " + rs.getDate("birthday"));
                System.out.println("sex : " + rs.getInt("sex"));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }



        // đóng

        closeConnection(conn);

        System.out.println("status : "+conn.isClosed());

        // Flow chung cho tất cả thao tác
        // B1 : mở kết nối
        // B2 : tạo 1 đối tượng Statement để tạo SQL
        // B3 : thực thi statement
        // B4:  Xử lí kết quả nếu có
        // B5 : đóng kết nối

    }
}
