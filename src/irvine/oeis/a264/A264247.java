package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264247 Number of (3+1)X(n+1) arrays of permutations of 0..n*4+3 with each element having directed index change 0,0 1,1 0,-1 -1,1 or 0,-2.
 * @author Gregory Morse
 */
public class A264247 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264247() {
    super(1, 4, 2, false, new int[] {-1, 1}, new int[] {0, -2}, new int[] {0, -1}, new int[] {0, 0}, new int[] {1, 1});
  }
}
