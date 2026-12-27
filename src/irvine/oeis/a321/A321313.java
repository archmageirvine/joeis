package irvine.oeis.a321;

import irvine.math.z.Z;

/**
 * A321313 Number of permutations of [n] with equal lengths of the longest increasing subsequence and the longest decreasing subsequence.
 * @author Gregory Morse
 */
public class A321313 extends A321273 {

  /** Construct the sequence. */
  public A321313() {
    super((w, h) -> w.equals(h) ? Z.ONE : Z.ZERO);
  }
}
