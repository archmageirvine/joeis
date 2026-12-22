package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A365172 The sum of divisors d of n such that gcd(d, n/d) is a square.
 * @author Gregory Morse
 */
public class A365172 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A365172() {
    super(1, (p, e) -> {
      Z sum = Z.ZERO;
      for (int k = 0; k <= e; ++k) {
        if (Math.min(k, e - k) % 2 == 0) {
          sum = sum.add(p.pow(k));
        }
      }
      return sum;
    });
  }
}
