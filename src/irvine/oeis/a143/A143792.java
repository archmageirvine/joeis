package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A143792 a(n) = the number of distinct prime divisors, p, of n that, when p is represented in binary, each p occurs at least once in the binary representation of n.
 * @author Gregory Morse
 */
public class A143792 extends LambdaSequence {

  /** Construct the sequence. */
  public A143792() {
    super(1, n -> Z.valueOf(DivisorDigitFunctions.primeSubstringCount(n)));
  }
}
