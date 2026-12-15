package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254206
 * @author Gregory Morse
 */
public class A254206 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254206() {
    super(Mode.LENGTH, 3, Rule.BOTH, false);
  }
}
