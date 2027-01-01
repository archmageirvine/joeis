package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A386437 Alternating sum of the numbers in the trajectory of n for the 3x+1 problem.
 * @author Gregory Morse
 */
public class A386437 extends CollatzStatistic {

  /** Construct the sequence. */
  public A386437() {
    super(orbit -> {
      Z sum = Z.ZERO;
      for (int k = orbit.size() - 1; k >= 0; --k) {
        sum = orbit.get(k).subtract(sum);
      }
      return sum;
    });
  }
}
