package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A241534 Number of integer arithmetic means of 2 distinct divisors of n.
 * @author Gregory Morse
 */
public class A241534 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A241534() {
    super(1, 1, true, (n, x, y) -> x.isEven() == y.isEven() ? Z.ONE : Z.ZERO);
  }
}
