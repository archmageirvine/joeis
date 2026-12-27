package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A358434 Number of odd middle divisors of n, where "middle divisor" means a divisor in the half-open interval [sqrt(n/2), sqrt(n*2)).
 * @author Gregory Morse
 */
public class A358434 extends LambdaSequence {

  /** Construct the sequence. */
  public A358434() {
    super(1, n -> Z.valueOf(DivisorDigitFunctions.middle(n, 1).size()));
  }
}
