package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254223
 * @author Gregory Morse
 */
public class A254223 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254223() {
    super(Mode.LENGTH, 6, Rule.BOTH, true);
  }
}
