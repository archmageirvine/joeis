package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254221
 * @author Gregory Morse
 */
public class A254221 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254221() {
    super(Mode.LENGTH, 4, Rule.BOTH, true);
  }
}
