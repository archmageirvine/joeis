package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255710
 * @author Gregory Morse
 */
public class A255710 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255710() {
    super(Mode.ALPHABET, 4, Rule.NONPRIME, true);
  }
}
