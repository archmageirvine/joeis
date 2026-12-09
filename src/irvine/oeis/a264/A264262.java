package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264262 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change 0,1 0,-1 0,2 1,0 or -1,0.
 * @author Gregory Morse
 */
public class A264262 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264262() {
    super(1, 7, 2, false, 0, new int[] {-1, 0}, new int[] {0, -1}, new int[] {0, 1}, new int[] {0, 2}, new int[] {1, 0});
  }
}
