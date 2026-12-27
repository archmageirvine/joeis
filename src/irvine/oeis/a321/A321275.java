package irvine.oeis.a321;

import irvine.math.z.Z;

/**
 * A321275 Sum over all permutations of [n] of the product of the lengths of longest increasing subsequence and longest decreasing subsequence.
 * @author Gregory Morse
 */
public class A321275 extends A321273 {

  /** Construct the sequence. */
  public A321275() {
    super((w, h) -> Z.valueOf((long) w * h));
  }
}
