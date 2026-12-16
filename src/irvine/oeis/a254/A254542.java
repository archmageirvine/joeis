package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254542 Number of length 4 1..(n+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254542 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254542() {
    super(Mode.LENGTH, 4, Rule.NONPRIME, false);
  }
}
