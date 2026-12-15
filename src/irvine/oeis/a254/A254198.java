package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254198
 * @author Gregory Morse
 */
public class A254198 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254198() {
    super(Mode.ALPHABET, 4, Rule.BOTH, false);
  }
}
