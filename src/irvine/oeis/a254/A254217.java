package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254217 Number of length n 1..(7+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254217 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254217() {
    super(Mode.ALPHABET, 9, Rule.BOTH, true);
  }
}
