package irvine.oeis.a263;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A263441 Number of nX3 arrays of permutations of 0..n*3-1 with each element moved a city block distance of 0 or 3.
 * @author Gregory Morse
 */
public class A263441 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A263441() {
    super(1, 3, 1, true, new int[] {-3, 0}, new int[] {-2, -1}, new int[] {-2, 1}, new int[] {-1, -2}, new int[] {-1, 2}, new int[] {0, -3}, new int[] {0, 0}, new int[] {0, 3}, new int[] {1, -2}, new int[] {1, 2}, new int[] {2, -1}, new int[] {2, 1}, new int[] {3, 0});
  }
}
