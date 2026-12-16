package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254206 Number of length 3 1..(n+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254206 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254206() {
    super(Mode.LENGTH, 3, Rule.BOTH, false);
  }
}
