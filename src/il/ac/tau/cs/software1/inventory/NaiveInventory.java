package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	private Collectible[] collectibles_array;
	private int count;

	public NaiveInventory() {
		collectibles_array = new Collectible[INITIAL_CAPACITY];
		count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == collectibles_array.length) {
			Collectible[] newArray = new Collectible[collectibles_array.length * 2];
			System.arraycopy(collectibles_array, 0, newArray, 0, collectibles_array.length);
			collectibles_array = newArray;
		}
		collectibles_array[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for (int i = 0; i < count; i++) {
			totalWeight += collectibles_array[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibles_array;
	}
}
