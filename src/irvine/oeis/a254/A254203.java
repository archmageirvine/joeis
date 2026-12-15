package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254203
 * @author Gregory Morse
 */
public class A254203 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254203() {
    super(Mode.ALPHABET, 9, Rule.BOTH, false);
  }
}
