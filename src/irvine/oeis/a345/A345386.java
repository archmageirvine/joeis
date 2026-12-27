package irvine.oeis.a345;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A345386 Non-palindromes whose largest proper divisor is a nontrivial (not a single-digit) palindrome.
 * @author Gregory Morse
 */
public class A345386 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A345386() {
    super(1, 2, n -> DecimalDivisorFunctions.largestProperPalindrome(n));
  }
}
