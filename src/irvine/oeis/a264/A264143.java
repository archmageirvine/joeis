package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264143 Number of (3+1)X(n+1) arrays of permutations of 0..n*4+3 with each element having index change +-(.,.) 0,0 1,-2 or 1,1.
 * @author Gregory Morse
 */
public class A264143 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264143() {
    super(1, 4, 2, false, new int[] {-1, -1}, new int[] {-1, 2}, new int[] {0, 0}, new int[] {1, -2}, new int[] {1, 1});
  }
}
