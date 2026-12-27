package irvine.oeis.a321;

import irvine.math.z.Z;

/**
 * A321315 Number of permutations of [n] where the length of the longest increasing subsequence is larger than or equal to the length of the longest decreasing subsequence.
 * @author Gregory Morse
 */
public class A321315 extends A321273 {

  /** Construct the sequence. */
  public A321315() {
    super((w, h) -> w >= h ? Z.ONE : Z.ZERO);
  }
}
