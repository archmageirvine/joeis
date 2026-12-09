package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264582 Number of (n+1)X(7+1) arrays of permutations of 0..n*8+7 with each element having directed index change 1,0 0,-1 1,2 or -1,1.
 * @author Gregory Morse
 */
public class A264582 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264582() {
    super(1, 8, 2, true, 0, new int[] {-1, 1}, new int[] {0, -1}, new int[] {1, 0}, new int[] {1, 2});
  }
}
