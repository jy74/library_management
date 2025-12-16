package com.rain.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.rain.bean.AdminBean;
import com.rain.bean.BookBean;
import com.rain.dao.AdminDao;
import com.rain.dao.BookDao;

/**
 * Servlet implementation class borrowServlet
 */
@WebServlet("/borrowServlet")
public class borrowServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public borrowServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        BookDao bookdao = new BookDao();
        int tip = Integer.parseInt(request.getParameter("tip"));

        if(tip == 1){  // 借书
            int bid = Integer.parseInt(request.getParameter("bid"));

            // 1. 检查库存
            BookBean book = bookdao.get_BookInfo(bid);
            if(book.getNum() <= 0){
                // 数量不足，返回错误码给前端处理
                response.getWriter().write("-4");
                return;
            }

            // 2. 获取 session 中的 admin 信息
            HttpSession session = request.getSession();
            String aid = (String)session.getAttribute("aid");
            AdminDao admindao = new AdminDao();
            AdminBean admin = admindao.get_AidInfo2(aid);
            // 3. 执行借阅
            bookdao.borrowBook(bid, admin);
            response.getWriter().write("1"); // 借阅成功
            response.sendRedirect("/books/select.jsp");

        }else{  // 还书
            int hid = Integer.parseInt(request.getParameter("hid"));
            int show = Integer.parseInt(request.getParameter("show"));

            bookdao.borrowBook2(hid);

            if(show == 1){
                response.sendRedirect("/books/borrow.jsp");
            }else{
                response.sendRedirect("/books/admin_borrow.jsp");
            }
        }
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
