package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402247 Sum of divisors d of n such that gcid(d, n/d) is squarefree, where gcid is the greatest common infinitary divisor.
 * @author Gregory Morse
 */
public class A402247 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402247() {
    super(1, (p, e) -> {
      Z sum = Z.ZERO;
      for (int k = 0; k <= e; ++k) {
        if ((k & (e - k)) <= 1) {
          sum = sum.add(p.pow(k));
        }
      }
      return sum;
    });
  }
}
