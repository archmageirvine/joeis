package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254535
 * @author Gregory Morse
 */
public class A254535 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254535() {
    super(Mode.ALPHABET, 6, Rule.NONPRIME, false);
  }
}
