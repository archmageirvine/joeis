package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254201 Number of length n 1..(5+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254201 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254201() {
    super(Mode.ALPHABET, 7, Rule.BOTH, false);
  }
}
