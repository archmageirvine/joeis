package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254208 Number of length 5 1..(n+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254208 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254208() {
    super(Mode.LENGTH, 5, Rule.BOTH, false);
  }
}
