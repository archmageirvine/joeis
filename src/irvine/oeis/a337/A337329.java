package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A337329 Sum of the products of all pairs of divisors of n, (d1,d2), such that d1|n, d2|n, d1|d2 and d1&lt;d2.
 * @author Gregory Morse
 */
public class A337329 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A337329() {
    super(1, 1, true, (n, x, y) -> y.mod(x).isZero() ? x.multiply(y) : Z.ZERO);
  }
}
