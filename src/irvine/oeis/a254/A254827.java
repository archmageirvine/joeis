package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254827 T(n,k)=Number of length n 1..(k+1) arrays with every leading partial sum divisible by 2, 3 or 5.
 * @author Gregory Morse
 */
public class A254827 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254827() {
    super(Mode.ARRAY, 0, Rule.DIVISIBLE, false, 2, 3, 5);
  }
}
