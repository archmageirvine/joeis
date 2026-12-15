package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254220
 * @author Gregory Morse
 */
public class A254220 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254220() {
    super(Mode.LENGTH, 3, Rule.BOTH, true);
  }
}
