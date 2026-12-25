package irvine.oeis.a266;

import irvine.oeis.base.OrderedDigitPalindromes;

/**
 * A266139 Volcano palindromes: palindromes not in A110784 such that removing one digit will result in a term in A110784.
 * @author Gregory Morse
 */
public class A266139 extends OrderedDigitPalindromes {

  /** Construct the sequence. */
  public A266139() {
    super(Mode.VOLCANO);
  }
}
