package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264626 Number of (n+1) X (6+1) arrays of permutations of 0..n*7+6 with each element having directed index change -2,0 -1,0 0,-1 or 1,1.
 * @author Gregory Morse
 */
public class A264626 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264626() {
    super(1, 7, 2, true, -1, new int[] {-2, 0}, new int[] {-1, 0}, new int[] {0, -1}, new int[] {1, 1});
  }
}
