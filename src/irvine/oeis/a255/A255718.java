package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255718
 * @author Gregory Morse
 */
public class A255718 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255718() {
    super(Mode.LENGTH, 3, Rule.NONPRIME, true);
  }
}
