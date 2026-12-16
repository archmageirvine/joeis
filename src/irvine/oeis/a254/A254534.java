package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254534 Number of length n 1..(3+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254534 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254534() {
    super(Mode.ALPHABET, 5, Rule.NONPRIME, false);
  }
}
