package irvine.oeis.a257;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A257059 Number of length n 1..(n+1) arrays with every leading partial sum divisible by 2 or 3.
 * @author Gregory Morse
 */
public class A257059 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A257059() {
    super(Mode.DIAGONAL, 0, Rule.DIVISIBLE, false, 2, 3);
  }
}
