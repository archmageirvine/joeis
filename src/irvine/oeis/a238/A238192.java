package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A238192 In the Collatz (3x+1) iteration of n, the last odd number before 1, or 0 if there is no such number.
 * @author Gregory Morse
 */
public class A238192 extends CollatzStatistic {

  /** Construct the sequence. */
  public A238192() {
    super(orbit -> {
      for (int k = orbit.size() - 2; k >= 0; --k) {
        if (orbit.get(k).isOdd()) {
          return orbit.get(k);
        }
      }
      return Z.ZERO;
    });
  }
}
