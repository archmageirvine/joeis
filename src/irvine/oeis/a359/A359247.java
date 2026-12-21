package irvine.oeis.a359;

import irvine.oeis.CollatzStatistic;

/**
 * A359247 The bottom entry in the absolute difference triangle of the elements in the Collatz trajectory of n.
 * @author Gregory Morse
 */
public class A359247 extends CollatzStatistic {

  /** Construct the sequence. */
  public A359247() {
    super(orbit -> {
      for (int k = orbit.size() - 1; k > 0; --k) {
        for (int j = 0; j < k; ++j) {
          orbit.set(j, orbit.get(j).subtract(orbit.get(j + 1)).abs());
        }
      }
      return orbit.get(0);
    });
  }
}
