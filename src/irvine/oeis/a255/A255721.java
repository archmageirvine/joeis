package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255721
 * @author Gregory Morse
 */
public class A255721 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255721() {
    super(Mode.LENGTH, 6, Rule.NONPRIME, true);
  }
}
