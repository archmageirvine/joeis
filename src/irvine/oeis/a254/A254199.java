package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254199 Number of length n 1..(3+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254199 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254199() {
    super(Mode.ALPHABET, 5, Rule.BOTH, false);
  }
}
