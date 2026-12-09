package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264555 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change -1,1 -1,2 1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264555 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264555() {
    super(1, 7, 2, false, 1, new int[] {-1, 1}, new int[] {-1, 2}, new int[] {0, -1}, new int[] {1, 0});
  }
}
