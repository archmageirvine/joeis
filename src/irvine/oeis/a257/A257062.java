package irvine.oeis.a257;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A257062 T(n,k)=Number of length n 1..(k+1) arrays with every leading partial sum divisible by 2 or 3.
 * @author Gregory Morse
 */
public class A257062 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A257062() {
    super(Mode.ARRAY, 0, Rule.DIVISIBLE, false, 2, 3);
  }
}
