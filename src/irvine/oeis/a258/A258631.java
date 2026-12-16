package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258631 T(n,k)=Number of length n 1..(k+1) arrays with every leading partial sum divisible by 2, 3, 5 or 7.
 * @author Gregory Morse
 */
public class A258631 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258631() {
    super(Mode.ARRAY, 0, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
