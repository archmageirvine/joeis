package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402248 Sum of divisors d of n such that gcid(d, n/d) is an exponentially odd number, where gcid is the greatest common infinitary divisor.
 * @author Gregory Morse
 */
public class A402248 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402248() {
    super(1, (p, e) -> {
      Z sum = Z.ZERO;
      for (int k = 0; k <= e; ++k) {
        if ((k & (e - k)) == 0 || (k & (e - k) & 1) != 0) {
          sum = sum.add(p.pow(k));
        }
      }
      return sum;
    });
  }
}
