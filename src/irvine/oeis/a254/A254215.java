package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254215 Number of length n 1..(5+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254215 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254215() {
    super(Mode.ALPHABET, 7, Rule.BOTH, true);
  }
}
