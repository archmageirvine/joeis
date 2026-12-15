package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254544
 * @author Gregory Morse
 */
public class A254544 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254544() {
    super(Mode.LENGTH, 6, Rule.NONPRIME, false);
  }
}
