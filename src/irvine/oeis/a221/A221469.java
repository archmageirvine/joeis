package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A221469 Number of increasing peak values in the Collatz (3x+1) iteration of n.
 * @author Gregory Morse
 */
public class A221469 extends CollatzStatistic {

  /** Construct the sequence. */
  public A221469() {
    super(orbit -> {
      Z max = orbit.get(0);
      long count = 0;
      for (final Z x : orbit) {
        if (x.compareTo(max) > 0) {
          max = x;
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
