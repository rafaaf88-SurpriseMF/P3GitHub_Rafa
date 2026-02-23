package clasesTemaSiete;

public class Bombilla {
	
	private boolean estado=false;
	
	public boolean getEstado() {
		return this.estado;
	}
	
	public void cambiarEstado() {
		this.estado=!estado;
	}

}
