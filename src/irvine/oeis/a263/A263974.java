package irvine.oeis.a263;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A263974 Number of (2+1)X(n+1) arrays of permutations of 0..n*3+2 with each element having index change (+-,+-) 0,2 1,1 or 1,0.
 * @author Gregory Morse
 */
public class A263974 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A263974() {
    super(1, 3, 2, false, new int[] {-1, -1}, new int[] {-1, 0}, new int[] {-1, 1}, new int[] {0, -2}, new int[] {0, 2}, new int[] {1, -1}, new int[] {1, 0}, new int[] {1, 1});
  }
}
