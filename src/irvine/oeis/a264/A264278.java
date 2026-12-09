package irvine.oeis.a264;

import irvine.oeis.GridIntervalDisplacementPermutation;

/**
 * A264278 Number of (7+1) X (n+1) arrays of permutations of 0..n*8+7 with each element having index change +-(.,.) 0,0 1,0 or 1,2.
 * @author Gregory Morse
 */
public class A264278 extends GridIntervalDisplacementPermutation {

  /** Construct the sequence. */
  public A264278() {
    super(1, 8, 2, false, -1, new int[] {-1, -2}, new int[] {-1, 0}, new int[] {0, 0}, new int[] {1, 0}, new int[] {1, 2});
  }
}
