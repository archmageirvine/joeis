package irvine.oeis.a213;

import irvine.oeis.NonprimeSubstrings;

/**
 * A213320 Numbers such that the number of nonprime substrings equals the number of digits (substrings with leading zeros are considered to be nonprime).
 * @author Gregory Morse
 */
public class A213320 extends NonprimeSubstrings {

  /** Construct the sequence. */
  public A213320() {
    super(DIGITS);
  }
}
