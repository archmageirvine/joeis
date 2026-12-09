package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264268 Number of (n+1)X(4+1) arrays of permutations of 0..n*5+4 with each element having index change +-(.,.) 0,0 1,0 or 1,2.
 * @author Gregory Morse
 */
public class A264268 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264268() {
    super(1, 5, 2, true, new int[] {-1, -2}, new int[] {-1, 0}, new int[] {0, 0}, new int[] {1, 0}, new int[] {1, 2});
  }
}
