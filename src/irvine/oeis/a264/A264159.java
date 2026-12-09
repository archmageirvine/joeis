package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264159 Number of (n+1) X (2+1) arrays of permutations of 0..n*3+2 with each element having directed index change 0,1 0,-1 0,2 1,0 -1,0 or 2,0.
 * @author Gregory Morse
 */
public class A264159 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264159() {
    super(1, 3, 2, true, new int[] {-1, 0}, new int[] {0, -1}, new int[] {0, 1}, new int[] {0, 2}, new int[] {1, 0}, new int[] {2, 0});
  }
}
