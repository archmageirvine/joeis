package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254205
 * @author Gregory Morse
 */
public class A254205 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254205() {
    super(Mode.LENGTH, 2, Rule.BOTH, false);
  }
}
