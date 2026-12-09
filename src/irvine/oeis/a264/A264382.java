package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264382 Number of (4+1)X(n+1) arrays of permutations of 0..n*5+4 with each element having directed index change 2,-2 -1,0 -1,2 1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264382 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264382() {
    super(1, 5, 2, false, new int[] {-1, 0}, new int[] {-1, 2}, new int[] {0, -1}, new int[] {1, 0}, new int[] {2, -2});
  }
}
