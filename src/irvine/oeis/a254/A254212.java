package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254212
 * @author Gregory Morse
 */
public class A254212 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254212() {
    super(Mode.ALPHABET, 4, Rule.BOTH, true);
  }
}
