package irvine.oeis.a321;

import irvine.math.z.Z;

/**
 * A321314 Number of permutations of [n] where the length of the longest increasing subsequence is larger than the length of the longest decreasing subsequence.
 * @author Gregory Morse
 */
public class A321314 extends A321273 {

  /** Construct the sequence. */
  public A321314() {
    super((w, h) -> w > h ? Z.ONE : Z.ZERO);
  }
}
