package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264058 Number of (n+1) X (7+1) arrays of permutations of 0..n*8+7 with each element having index change +-(.,.) 0,0 1,2 or 2,-2.
 * @author Gregory Morse
 */
public class A264058 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264058() {
    super(1, 8, 2, true, 0, new int[] {-2, 2}, new int[] {-1, -2}, new int[] {0, 0}, new int[] {1, 2}, new int[] {2, -2});
  }
}
