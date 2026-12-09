package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264214 Number of (n+1)X(5+1) arrays of permutations of 0..n*6+5 with each element having directed index change 0,0 0,1 1,0 -1,0 or 0,-2.
 * @author Gregory Morse
 */
public class A264214 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264214() {
    super(1, 6, 2, true, new int[] {-1, 0}, new int[] {0, -2}, new int[] {0, 0}, new int[] {0, 1}, new int[] {1, 0});
  }
}
