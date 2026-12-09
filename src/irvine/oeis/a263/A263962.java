package irvine.oeis.a263;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A263962 Number of (n+1)X(4+1) arrays of permutations of 0..n*5+4 with each element having index change (+-,+-) 0,0 1,1 or 1,2.
 * @author Gregory Morse
 */
public class A263962 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A263962() {
    super(1, 5, 2, true, new int[] {-1, -2}, new int[] {-1, -1}, new int[] {-1, 1}, new int[] {-1, 2}, new int[] {0, 0}, new int[] {1, -2}, new int[] {1, -1}, new int[] {1, 1}, new int[] {1, 2});
  }
}
