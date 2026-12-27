package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A175242 a(n) = the number of divisors of n that are palindromes when written in binary.
 * @author Gregory Morse
 */
public class A175242 extends LambdaSequence {

  /** Construct the sequence. */
  public A175242() {
    super(1, n -> Z.valueOf(DivisorDigitFunctions.palindromeCount(n)));
  }
}
