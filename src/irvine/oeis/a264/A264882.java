package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264882 Number of (5+1)X(n+1) arrays of permutations of 0..n*6+5 with each element having directed index change 0,1 0,-1 -2,0 or 1,1.
 * @author Gregory Morse
 */
public class A264882 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264882() {
    super(1, 6, 2, false, new int[] {-2, 0}, new int[] {0, -1}, new int[] {0, 1}, new int[] {1, 1});
  }
}
