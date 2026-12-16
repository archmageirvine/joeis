package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254947 T(n,k) is the number of length n 1..(k+1) arrays with every leading partial sum divisible by 2, 3, 5, 7 or 11.
 * @author Gregory Morse
 */
public class A254947 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254947() {
    super(Mode.ARRAY, 0, Rule.DIVISIBLE, false, 2, 3, 5, 7, 11);
  }
}
