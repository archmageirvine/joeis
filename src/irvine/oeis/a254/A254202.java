package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254202
 * @author Gregory Morse
 */
public class A254202 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254202() {
    super(Mode.ALPHABET, 8, Rule.BOTH, false);
  }
}
