package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A336500 Number of divisors d|n with distinct prime multiplicities such that the quotient n/d also has distinct prime multiplicities.
 * @author Gregory Morse
 */
public class A336500 extends LambdaSequence {

  /** Construct the sequence. */
  public A336500() {
    super(1, n -> Z.valueOf(DivisorPairFunctions.distinctExponents(n)));
  }
}
