package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254213
 * @author Gregory Morse
 */
public class A254213 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254213() {
    super(Mode.ALPHABET, 5, Rule.BOTH, true);
  }
}
