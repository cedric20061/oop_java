package models;

public class Drone {
	private String ref;
	private boolean started;
	private int posX, posY, posZ;
	private int initX, initY, initZ;

	public Drone(String ref, int posX, int posY, int posZ) {
		this.ref = ref;
		this.started = false;
		this.initX = Math.max(0, posX);
		this.initY = Math.max(0, posY);
		this.initZ = Math.max(0, posZ);
		this.posX = this.initX;
		this.posY = this.initY;
		this.posZ = this.initZ;
	}

	public Drone(String ref) {
		this(ref, 0, 0, 0);
	}

	public String getRef() { return ref; }
	public int getPosX() { return posX; }
	public int getPosY() { return posY; }
	public int getPosZ() { return posZ; }

	public void startDrone() {
		this.started = true;
		System.out.println("Drone " + ref + " started.");
	}

	public void moveDrone(int dX, int dY, int dZ) {
		if (!started) {
			System.out.println("Drone not started !!!");
			return;
		}

		posX += dX;
		posY += dY;
		posZ = Math.max(0, posZ + dZ);

		if (posZ == 0 && dZ < 0) {
			System.out.println("Drone crashed !!!");
		}
	}

	public int getDistanceFromInit() {
		return (int) Math.sqrt(
				Math.pow(posX - initX, 2) + 
				Math.pow(posY - initY, 2) + 
				Math.pow(posZ - initZ, 2)
				);
	}

	public void alertIfTooClose(Drone other, int threshold) {
		double distance = Math.sqrt(
				Math.pow(this.posX - other.posX, 2) +
				Math.pow(this.posY - other.posY, 2) +
				Math.pow(this.posZ - other.posZ, 2)
				);
		boolean isNear = distance <= threshold;
		if (isNear) {
			System.out.println("Alerte : " + ref + " est trop proche de " + other.ref + " !");
		}
	}
}
