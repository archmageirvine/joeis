package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264486 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having directed index change 2,-1 1,0 2,1 0,-1 -2,-2 or -1,0.
 * @author Gregory Morse
 */
public class A264486 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264486() {
    super(1, 4, 2, true, new int[] {-2, -2}, new int[] {-1, 0}, new int[] {0, -1}, new int[] {1, 0}, new int[] {2, -1}, new int[] {2, 1});
  }
}
