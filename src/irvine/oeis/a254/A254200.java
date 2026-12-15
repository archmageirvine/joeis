package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254200
 * @author Gregory Morse
 */
public class A254200 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254200() {
    super(Mode.ALPHABET, 6, Rule.BOTH, false);
  }
}
