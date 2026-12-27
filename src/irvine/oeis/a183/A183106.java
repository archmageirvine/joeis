package irvine.oeis.a183;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A183106 Numbers k such that sum of palindromic divisors of k (A088000(k)) is palindromic.
 * @author Gregory Morse
 */
public class A183106 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A183106() {
    super(1, 1, n -> DecimalDivisorFunctions.palindrome(DecimalDivisorFunctions.palindromicSum(n)));
  }
}
