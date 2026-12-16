package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254540 Number of length 2 1..(n+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254540 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254540() {
    super(Mode.LENGTH, 2, Rule.NONPRIME, false);
  }
}
