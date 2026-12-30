package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A094518 Number of pairs (x,y) of divisors of n with x&lt;y such that also x+y is a divisor of n.
 * @author Gregory Morse
 */
public class A094518 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A094518() {
    super(1, 1, true, (n, x, y) -> n.mod(x.add(y)).isZero() ? Z.ONE : Z.ZERO);
  }
}
