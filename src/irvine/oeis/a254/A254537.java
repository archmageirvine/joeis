package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254537 Number of length n 1..(6+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254537 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254537() {
    super(Mode.ALPHABET, 8, Rule.NONPRIME, false);
  }
}
