package irvine.oeis.a263;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A263976 Number of (4+1)X(n+1) arrays of permutations of 0..n*5+4 with each element having index change (+-,+-) 0,2 1,1 or 1,0.
 * @author Gregory Morse
 */
public class A263976 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A263976() {
    super(1, 5, 2, false, new int[] {-1, -1}, new int[] {-1, 0}, new int[] {-1, 1}, new int[] {0, -2}, new int[] {0, 2}, new int[] {1, -1}, new int[] {1, 0}, new int[] {1, 1});
  }
}
