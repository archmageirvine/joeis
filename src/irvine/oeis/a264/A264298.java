package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264298 Number of (n+1) X (6+1) arrays of permutations of 0..n*7+6 with each element having directed index change 0,1 0,-2 1,0 or -1,0.
 * @author Gregory Morse
 */
public class A264298 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264298() {
    super(1, 7, 2, true, 0, new int[] {-1, 0}, new int[] {0, -2}, new int[] {0, 1}, new int[] {1, 0});
  }
}
