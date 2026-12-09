package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264634 Number of (7+1)X(n+1) arrays of permutations of 0..n*8+7 with each element having directed index change -2,0 -1,0 0,-1 or 1,1.
 * @author Gregory Morse
 */
public class A264634 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264634() {
    super(1, 8, 2, false, 0, new int[] {-2, 0}, new int[] {-1, 0}, new int[] {0, -1}, new int[] {1, 1});
  }
}
