package service;

public class Livro {
	private int codigo;
	private String titulo, genero, autor, editora, dataCompra;
		public int getCodigo() {
		return codigo;
		}
		public void setCodigo(int codigo) {
			this.codigo = codigo;
		}
		public String getTitulo() {
			return titulo;
			}
		public void setTitulo(String titulo) {
				this.titulo = titulo;
		}
		public void setGenero(String genero) {
			this.genero = genero;
		}
		public String getGenero() {
				return genero;
		}
		public void setAutor(String autor) {
					this.autor = autor;
		}
		public String getAutor() {
		return autor;
		}
		public void setEditora(String editora) {
						this.editora = editora;
		}
		public String getEditora() {
						return editora;
		}
		public void setdataCompra(String dataCompra) {
						this.dataCompra = dataCompra;
		}
		public String getdataCompra() {
						return dataCompra;
		}
					
}
