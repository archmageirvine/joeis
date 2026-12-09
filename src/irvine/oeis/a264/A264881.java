package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264881 Number of (4+1) X (n+1) arrays of permutations of 0..n*5+4 with each element having directed index change 0,1 0,-1 -2,0 or 1,1.
 * @author Gregory Morse
 */
public class A264881 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264881() {
    super(1, 5, 2, false, new int[] {-2, 0}, new int[] {0, -1}, new int[] {0, 1}, new int[] {1, 1});
  }
}
