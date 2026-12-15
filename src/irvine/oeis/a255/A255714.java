package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255714
 * @author Gregory Morse
 */
public class A255714 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255714() {
    super(Mode.ALPHABET, 8, Rule.NONPRIME, true);
  }
}
