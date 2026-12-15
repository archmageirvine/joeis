package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254219
 * @author Gregory Morse
 */
public class A254219 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254219() {
    super(Mode.LENGTH, 2, Rule.BOTH, true);
  }
}
