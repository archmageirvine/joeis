package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A332085 Number of ordered pairs of divisors of n, (d1,d2), such that d1 is prime and d1 &lt;= d2.
 * @author Gregory Morse
 */
public class A332085 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A332085() {
    super(1, 1, false, (n, x, y) -> x.isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
