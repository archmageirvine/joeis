package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264556 Number of (7+1)X(n+1) arrays of permutations of 0..n*8+7 with each element having directed index change -1,1 -1,2 1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264556 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264556() {
    super(1, 8, 2, false, 1, new int[] {-1, 1}, new int[] {-1, 2}, new int[] {0, -1}, new int[] {1, 0});
  }
}
