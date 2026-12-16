package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254538 Number of length n 1..(7+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254538 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254538() {
    super(Mode.ALPHABET, 9, Rule.NONPRIME, false);
  }
}
