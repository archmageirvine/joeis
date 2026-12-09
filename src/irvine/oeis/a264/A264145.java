package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264145 Number of (5+1)X(n+1) arrays of permutations of 0..n*6+5 with each element having index change +-(.,.) 0,0 1,-2 or 1,1.
 * @author Gregory Morse
 */
public class A264145 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264145() {
    super(1, 6, 2, false, new int[] {-1, -1}, new int[] {-1, 2}, new int[] {0, 0}, new int[] {1, -2}, new int[] {1, 1});
  }
}
