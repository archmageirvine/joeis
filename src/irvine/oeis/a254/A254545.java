package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254545 Number of length 7 1..(n+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254545 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254545() {
    super(Mode.LENGTH, 7, Rule.NONPRIME, false);
  }
}
