package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254535 Number of length n 1..(4+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254535 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254535() {
    super(Mode.ALPHABET, 6, Rule.NONPRIME, false);
  }
}
