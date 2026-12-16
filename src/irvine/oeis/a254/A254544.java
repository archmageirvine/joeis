package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254544 Number of length 6 1..(n+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254544 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254544() {
    super(Mode.LENGTH, 6, Rule.NONPRIME, false);
  }
}
