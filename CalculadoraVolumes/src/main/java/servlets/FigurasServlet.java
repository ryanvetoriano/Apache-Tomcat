package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FigurasServlet
 */
@WebServlet("/FigurasServlet")
public class FigurasServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public FigurasServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 1. Configurar o tipo de resposta para HTML e codificação UTF-8
		response.setContentType("text/html;charset=UTF-8");

		// 2. Capturar os dados (Cuidado: o nome no HTML deve ser "Entrada" com E
		// maiúsculo ou minúsculo conforme o form)
		double entrada = Double.parseDouble(request.getParameter("entrada"));
		int figura = Integer.parseInt(request.getParameter("figura"));

		String resultadoStr = "";
		String nomeFigura = "";

		if (figura == 1) {
			model.Cubo cubo = new model.Cubo(entrada);
			resultadoStr = String.format("%.2f", cubo.calcularVolume());
			nomeFigura = "Cubo";
		} else {
			model.Esfera esfera = new model.Esfera(entrada);
			resultadoStr = String.format("%.2f", esfera.calcularVolume());
			nomeFigura = "Esfera";
		}

		PrintWriter out = response.getWriter();

		// 3. Gerar o HTML Estilizado
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Resultado do Cálculo</title>");
		out.println("<style>");
		out.println(
				"body { font-family: 'Segoe UI', sans-serif; background: #f0f2f5; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }");
		out.println(
				".card { background: white; padding: 2rem; border-radius: 20px; box-shadow: 0 10px 25px rgba(0,0,0,0.1); text-align: center; max-width: 350px; width: 90%; }");
		out.println("h2 { color: #666; font-size: 1rem; text-transform: uppercase; margin-bottom: 5px; }");
		out.println(".valor { color: #1a73e8; font-size: 3rem; font-weight: bold; margin: 10px 0; }");
		out.println(".unit { color: #888; font-size: 1rem; margin-bottom: 20px; }");
		out.println(
				".btn { display: inline-block; text-decoration: none; background: #1a73e8; color: white; padding: 10px 25px; border-radius: 10px; font-weight: bold; transition: 0.3s; }");
		out.println(".btn:hover { background: #1557b0; }");
		out.println("</style>");
		out.println("</head>");
		out.println("<body>");
		out.println("<div class='card'>");
		out.println("  <h2>Volume do " + nomeFigura + "</h2>");
		out.println("  <div class='valor'>" + resultadoStr + "</div>");
		out.println("  <div class='unit'>unidades cúbicas</div>");
		out.println("  <a href='javascript:history.back()' class='btn'>Fazer novo cálculo</a>");
		out.println("</div>");
		out.println("</body>");
		out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
