package irvine.oeis.a232;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A232892 Numbers whose sum of proper square divisors is a palindrome in base 10 having at least two digits.
 * @author Gregory Morse
 */
public class A232892 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A232892() {
    super(1, 1, n -> DecimalDivisorFunctions.squareSumPalindrome(n, false));
  }
}
