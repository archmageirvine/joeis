package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264633 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change -2,0 -1,0 0,-1 or 1,1.
 * @author Gregory Morse
 */
public class A264633 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264633() {
    super(1, 7, 2, false, 0, new int[] {-2, 0}, new int[] {-1, 0}, new int[] {0, -1}, new int[] {1, 1});
  }
}
