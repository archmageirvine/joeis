package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254539 T(n,k)=Number of length n 1..(k+2) arrays with no leading partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254539 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254539() {
    super(Mode.ARRAY, 0, Rule.NONPRIME, false);
  }
}
