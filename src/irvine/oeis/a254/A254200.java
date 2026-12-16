package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254200 Number of length n 1..(4+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254200 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254200() {
    super(Mode.ALPHABET, 6, Rule.BOTH, false);
  }
}
