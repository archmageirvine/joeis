package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254202 Number of length n 1..(6+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254202 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254202() {
    super(Mode.ALPHABET, 8, Rule.BOTH, false);
  }
}
