package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254203 Number of length n 1..(7+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254203 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254203() {
    super(Mode.ALPHABET, 9, Rule.BOTH, false);
  }
}
