package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254543 Number of length 5 1..(n+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254543 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254543() {
    super(Mode.LENGTH, 5, Rule.NONPRIME, false);
  }
}
