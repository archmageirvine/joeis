package irvine.oeis.a321;

import irvine.math.z.Z;

/**
 * A321277 One half of the sum over all permutations of [n] of the absolute difference between the length of the longest increasing subsequence and the length of the longest decreasing subsequence.
 * @author Gregory Morse
 */
public class A321277 extends A321273 {

  /** Construct the sequence. */
  public A321277() {
    super((w, h) -> Z.valueOf(Math.max(0, w - h)));
  }
}
