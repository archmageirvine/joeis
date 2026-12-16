package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254533 Number of length n 1..(2+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254533 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254533() {
    super(Mode.ALPHABET, 4, Rule.NONPRIME, false);
  }
}
