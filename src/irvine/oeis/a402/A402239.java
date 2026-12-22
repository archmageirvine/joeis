package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402239 Number of divisors d of n such that gcd(d, n/d) is a cube.
 * @author Gregory Morse
 */
public class A402239 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402239() {
    super(1, (p, e) -> {
      Z sum = Z.ZERO;
      for (int k = 0; k <= e; ++k) {
        if (Math.min(k, e - k) % 3 == 0) {
          sum = sum.add(1);
        }
      }
      return sum;
    });
  }
}
