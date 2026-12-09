package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264625 Number of (n+1)X(5+1) arrays of permutations of 0..n*6+5 with each element having directed index change -2,0 -1,0 0,-1 or 1,1.
 * @author Gregory Morse
 */
public class A264625 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264625() {
    super(1, 6, 2, true, new int[] {-2, 0}, new int[] {-1, 0}, new int[] {0, -1}, new int[] {1, 1});
  }
}
