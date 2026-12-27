package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A143262 a(n) = the number of times the binary representation of the number of divisors of n occurs in the binary representation of n.
 * @author Gregory Morse
 */
public class A143262 extends LambdaSequence {

  /** Construct the sequence. */
  public A143262() {
    super(1, n -> Z.valueOf(DivisorDigitFunctions.divisorCountOccurrences(n)));
  }
}
