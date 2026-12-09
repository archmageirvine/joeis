package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264538 Number of (5+1)X(n+1) arrays of permutations of 0..n*6+5 with each element having directed index change -2,-2 -1,0 0,1 or 1,0.
 * @author Gregory Morse
 */
public class A264538 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264538() {
    super(1, 6, 2, false, new int[] {-2, -2}, new int[] {-1, 0}, new int[] {0, 1}, new int[] {1, 0});
  }
}
