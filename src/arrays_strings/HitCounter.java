package arrays_strings;

class HitCounter {
  private int[] hits = new int[300];
  private int[] timestamps = new int[300];

  public HitCounter() {
  }

  public void hit(int timestamp) {
    int bucket = timestamp % 300;

    if (timestamps[bucket] == timestamp) {
      hits[bucket]++;
    } else {
      hits[bucket] = 1;
      timestamps[bucket] = timestamp;
    }
  }

  public int getHits(int timestamp) {
    int totalHits = 0;

    for (int i = 0; i < hits.length; i++) {
      if (timestamp - timestamps[i] < 300) {
        totalHits += hits[i];
      }
    }

    return totalHits;
  }
}
