package irvine.oeis.a263;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A263814 Number of (n+1)X(4+1) arrays of permutations of 0..n*5+4 with each element having index change (+-,+-) 0,0 0,1 0,2 or 1,0.
 * @author Gregory Morse
 */
public class A263814 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A263814() {
    super(1, 5, 2, true, new int[] {-1, 0}, new int[] {0, -2}, new int[] {0, -1}, new int[] {0, 0}, new int[] {0, 1}, new int[] {0, 2}, new int[] {1, 0});
  }
}
