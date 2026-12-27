package irvine.oeis.a183;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A183108 Numbers m such that sum of divisors of m and sum of palindromic divisors of m are both palindromic.
 * @author Gregory Morse
 */
public class A183108 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A183108() {
    super(1, 1, n -> DecimalDivisorFunctions.palindrome(Functions.SIGMA1.z(n)) && DecimalDivisorFunctions.palindrome(DecimalDivisorFunctions.palindromicSum(n)));
  }
}
