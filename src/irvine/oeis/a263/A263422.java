package irvine.oeis.a263;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A263422 Number of nX4 arrays of permutations of 0..n*4-1 with each element moved a city block distance of 0 or 2.
 * @author Gregory Morse
 */
public class A263422 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A263422() {
    super(1, 4, 1, true, new int[] {-2, 0}, new int[] {-1, -1}, new int[] {-1, 1}, new int[] {0, -2}, new int[] {0, 0}, new int[] {0, 2}, new int[] {1, -1}, new int[] {1, 1}, new int[] {2, 0});
  }
}
