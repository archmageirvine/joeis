package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A192137 Numbers m such that their concatenation of prime divisors are palindromic numbers.
 * @author Gregory Morse
 */
public class A192137 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A192137() {
    super(1, 2, n -> DecimalDivisorFunctions.palindrome(DecimalDivisorFunctions.primeWord(Z.valueOf(n))));
  }
}
