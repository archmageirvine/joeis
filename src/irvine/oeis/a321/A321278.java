package irvine.oeis.a321;

import irvine.math.z.Z;

/**
 * A321278 One half of the sum over all permutations of [n] of the squared difference between the length of the longest increasing subsequence and the length of the longest decreasing subsequence.
 * @author Gregory Morse
 */
public class A321278 extends A321273 {

  /** Construct the sequence. */
  public A321278() {
    super((w, h) -> Z.valueOf(Math.max(0, w - h)).square());
  }
}
