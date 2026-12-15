package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254224
 * @author Gregory Morse
 */
public class A254224 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254224() {
    super(Mode.LENGTH, 7, Rule.BOTH, true);
  }
}
