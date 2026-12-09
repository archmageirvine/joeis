package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264510 Number of (4+1) X (n+1) arrays of permutations of 0..n*5+4 with each element having directed index change -1,1 0,-1 0,1 or 1,0.
 * @author Gregory Morse
 */
public class A264510 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264510() {
    super(1, 5, 2, false, new int[] {-1, 1}, new int[] {0, -1}, new int[] {0, 1}, new int[] {1, 0});
  }
}
