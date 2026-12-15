package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255712
 * @author Gregory Morse
 */
public class A255712 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255712() {
    super(Mode.ALPHABET, 6, Rule.NONPRIME, true);
  }
}
