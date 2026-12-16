package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254222 Number of length 5 1..(n+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254222 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254222() {
    super(Mode.LENGTH, 5, Rule.BOTH, true);
  }
}
