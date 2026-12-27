package irvine.oeis.a321;

import irvine.math.z.Z;

/**
 * A321274 Sum over all permutations of [n] of the minimum of the lengths of longest increasing subsequence and longest decreasing subsequence.
 * @author Gregory Morse
 */
public class A321274 extends A321273 {

  /** Construct the sequence. */
  public A321274() {
    super((w, h) -> Z.valueOf(Math.min(w, h)));
  }
}
