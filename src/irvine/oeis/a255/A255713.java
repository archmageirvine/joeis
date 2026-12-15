package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255713
 * @author Gregory Morse
 */
public class A255713 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255713() {
    super(Mode.ALPHABET, 7, Rule.NONPRIME, true);
  }
}
