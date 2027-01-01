package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A376996 Number of odd terms in the Collatz trajectory of n which are &gt; n and are a new record high among its odd terms.
 * @author Gregory Morse
 */
public class A376996 extends CollatzStatistic {

  /** Construct the sequence. */
  public A376996() {
    super(orbit -> {
      Z max = orbit.get(0);
      long count = 0;
      for (final Z x : orbit) {
        if (x.isOdd() && x.compareTo(max) > 0) {
          ++count;
          max = x;
        }
      }
      return Z.valueOf(count);
    });
  }
}
