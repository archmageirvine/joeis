package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264199 Number of (5+1)X(n+1) arrays of permutations of 0..n*6+5 with each element having index change +-(.,.) 0,0 0,2 or 2,1.
 * @author Gregory Morse
 */
public class A264199 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264199() {
    super(1, 6, 2, false, new int[] {-2, -1}, new int[] {0, -2}, new int[] {0, 0}, new int[] {0, 2}, new int[] {2, 1});
  }
}
