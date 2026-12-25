package irvine.oeis.a333;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A333423 Numbers that are palindromes in primorial base.
 * @author Gregory Morse
 */
public class A333423 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A333423() {
    super(1, true, true, (k, max) -> max, d -> true);
  }
}
