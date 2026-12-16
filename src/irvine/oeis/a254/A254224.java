package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254224 Number of length 7 1..(n+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254224 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254224() {
    super(Mode.LENGTH, 7, Rule.BOTH, true);
  }
}
