package irvine.oeis.a365;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A365174 The sum of divisors d of n such that gcd(d, n/d) is an exponentially odd number (A268335).
 * @author Gregory Morse
 */
public class A365174 extends LambdaSequence {

  /** Construct the sequence. */
  public A365174() {
    super(1, n -> DivisorPairFunctions.oddExponents(n, true));
  }
}
