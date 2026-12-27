package irvine.oeis.a321;

import irvine.math.z.Z;

/**
 * A321276 Sum over all permutations of [n] of the length of the longest increasing subsequence raised to the power of the length of the longest decreasing subsequence.
 * @author Gregory Morse
 */
public class A321276 extends A321273 {

  /** Construct the sequence. */
  public A321276() {
    super((w, h) -> Z.valueOf(w).pow(h));
  }
}
