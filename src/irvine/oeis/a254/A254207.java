package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254207 Number of length 4 1..(n+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254207 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254207() {
    super(Mode.LENGTH, 4, Rule.BOTH, false);
  }
}
