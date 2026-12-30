package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A337322 Number of ordered pairs of divisors of n, (d1,d2), such that d2 is prime and d1 &lt; d2.
 * @author Gregory Morse
 */
public class A337322 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A337322() {
    super(1, 1, true, (n, x, y) -> y.isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
