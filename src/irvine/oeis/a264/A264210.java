package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264210 Number of (4+1) X (n+1) arrays of permutations of 0..n*5+4 with each element having index change +-(.,.) 0,0 0,2 or 1,0.
 * @author Gregory Morse
 */
public class A264210 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264210() {
    super(1, 5, 2, false, new int[] {-1, 0}, new int[] {0, -2}, new int[] {0, 0}, new int[] {0, 2}, new int[] {1, 0});
  }
}
