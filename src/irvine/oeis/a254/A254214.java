package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254214
 * @author Gregory Morse
 */
public class A254214 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254214() {
    super(Mode.ALPHABET, 6, Rule.BOTH, true);
  }
}
