package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255720
 * @author Gregory Morse
 */
public class A255720 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255720() {
    super(Mode.LENGTH, 5, Rule.NONPRIME, true);
  }
}
