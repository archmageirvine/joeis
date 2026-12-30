package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A260073 Number of triples {x, y, x mod y} of three distinct divisors of n.
 * @author Gregory Morse
 */
public class A260073 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A260073() {
    super(1, 1, true, (n, x, y) -> !y.mod(x).isZero() && n.mod(y.mod(x)).isZero() ? Z.ONE : Z.ZERO);
  }
}
