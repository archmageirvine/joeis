package irvine.oeis.a110;

import irvine.oeis.base.OrderedDigitPalindromes;

/**
 * A110785 Palindromes in which the digits are in nonincreasing order halfway through.
 * @author Gregory Morse
 */
public class A110785 extends OrderedDigitPalindromes {

  /** Construct the sequence. */
  public A110785() {
    super(Mode.DECREASING);
  }
}
