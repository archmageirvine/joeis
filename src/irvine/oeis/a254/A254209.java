package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254209 Number of length 6 1..(n+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254209 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254209() {
    super(Mode.LENGTH, 6, Rule.BOTH, false);
  }
}
