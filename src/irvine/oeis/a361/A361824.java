package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A361824 Sum of odd middle divisors of n, where "middle divisor" means a divisor in the half-open interval [sqrt(n/2), sqrt(n*2)).
 * @author Gregory Morse
 */
public class A361824 extends LambdaSequence {

  /** Construct the sequence. */
  public A361824() {
    super(1, n -> DivisorDigitFunctions.middle(n, 1).stream().reduce(Z.ZERO, Z::add));
  }
}
