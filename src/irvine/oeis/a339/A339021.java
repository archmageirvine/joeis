package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A339021 Number of pairs of divisors of 2n, (d1,d2), such that d1 &lt; d2 and at least one of d1*d2 +- 1 is prime.
 * @author Gregory Morse
 */
public class A339021 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A339021() {
    super(1, 2, true, (n, x, y) -> x.multiply(y).subtract(1).isProbablePrime() || x.multiply(y).add(1).isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
