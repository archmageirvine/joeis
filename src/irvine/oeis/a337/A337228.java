package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A337228 Number of ordered pairs of divisors of n, (d1,d2), such that d2 is prime and d1 &lt;= d2.
 * @author Gregory Morse
 */
public class A337228 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A337228() {
    super(1, 1, false, (n, x, y) -> y.isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
