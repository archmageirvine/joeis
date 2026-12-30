package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A351613 Number of pairs of divisors of n, (d1,d2) d1&lt;=d2, such that d1+d2 is prime.
 * @author Gregory Morse
 */
public class A351613 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A351613() {
    super(1, 1, false, (n, x, y) -> x.add(y).isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
