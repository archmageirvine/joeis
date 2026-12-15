package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255715
 * @author Gregory Morse
 */
public class A255715 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255715() {
    super(Mode.ALPHABET, 9, Rule.NONPRIME, true);
  }
}
