package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254212 Number of length n 1..(2+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254212 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254212() {
    super(Mode.ALPHABET, 4, Rule.BOTH, true);
  }
}
