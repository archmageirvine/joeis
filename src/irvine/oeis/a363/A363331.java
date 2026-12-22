package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A363331 a(n) is the sum of divisors of n that are both coreful and infinitary.
 * @author Gregory Morse
 */
public class A363331 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A363331() {
    super(1, (p, e) -> {
      Z sum = Z.ZERO;
      for (int k = 0; k <= e; ++k) {
        if ((k & e) == k && k != 0) {
          sum = sum.add(p.pow(k));
        }
      }
      return sum;
    });
  }
}
