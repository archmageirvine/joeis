package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254213 Number of length n 1..(3+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254213 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254213() {
    super(Mode.ALPHABET, 5, Rule.BOTH, true);
  }
}
