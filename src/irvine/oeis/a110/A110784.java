package irvine.oeis.a110;

import irvine.oeis.base.OrderedDigitPalindromes;

/**
 * A110784 Palindromes in which the digits are in nondecreasing order halfway through.
 * @author Gregory Morse
 */
public class A110784 extends OrderedDigitPalindromes {

  /** Construct the sequence. */
  public A110784() {
    super(Mode.INCREASING);
  }
}
