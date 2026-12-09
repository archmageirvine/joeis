package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264521 Number of (3+1)X(n+1) arrays of permutations of 0..n*4+3 with each element having directed index change -1,0 0,2 -1,-2 or 1,0.
 * @author Gregory Morse
 */
public class A264521 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264521() {
    super(1, 4, 2, false, new int[] {-1, -2}, new int[] {-1, 0}, new int[] {0, 2}, new int[] {1, 0});
  }
}
