package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254198 Number of length n 1..(2+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254198 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254198() {
    super(Mode.ALPHABET, 4, Rule.BOTH, false);
  }
}
