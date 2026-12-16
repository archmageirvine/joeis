package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254204 T(n,k) = number of length n 1..(k+2) arrays with no leading or trailing partial sum equal to a prime.
 * @author Gregory Morse
 */
public class A254204 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254204() {
    super(Mode.ARRAY, 0, Rule.BOTH, false);
  }
}
