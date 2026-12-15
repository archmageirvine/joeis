package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254197
 * @author Gregory Morse
 */
public class A254197 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254197() {
    super(Mode.ALPHABET, 3, Rule.BOTH, false);
  }
}
