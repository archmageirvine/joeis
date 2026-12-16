package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254218 T(n,k) = number of length n 1..(k+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254218 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254218() {
    super(Mode.ARRAY, 0, Rule.BOTH, true);
  }
}
