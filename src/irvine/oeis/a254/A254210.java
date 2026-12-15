package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254210
 * @author Gregory Morse
 */
public class A254210 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254210() {
    super(Mode.LENGTH, 7, Rule.BOTH, false);
  }
}
