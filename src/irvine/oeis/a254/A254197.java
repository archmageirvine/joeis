package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254197 Number of length n 1..(1+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254197 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254197() {
    super(Mode.ALPHABET, 3, Rule.BOTH, false);
  }
}
