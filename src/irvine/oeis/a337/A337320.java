package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A337320 Number of ordered pairs of divisors of n, (d1,d2), such that d1 is prime and d1 &lt; d2.
 * @author Gregory Morse
 */
public class A337320 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A337320() {
    super(1, 1, true, (n, x, y) -> x.isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
