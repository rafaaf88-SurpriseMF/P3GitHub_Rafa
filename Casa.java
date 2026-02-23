package clasesTemaSiete;

public class Casa {
	
	private boolean interruptorGeneral=true;
	private Bombilla bombilla;
	
	public Casa(Bombilla bombilla) {
		this.bombilla=bombilla;
	}
	
	public boolean estadoInterruptor() {
		return this.interruptorGeneral;
	}
	
	public void cambiarEstadoGeneral() {
		this.interruptorGeneral=!interruptorGeneral;
	}
	
	public void estadoBombilla() {
		this.bombilla.cambiarEstado();
	}
	
	public boolean getBombilla() {
		return this.bombilla.getEstado();
	}
	
	
	
}
