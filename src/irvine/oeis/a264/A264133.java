package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264133 Number of (2+1)X(n+1) arrays of permutations of 0..n*3+2 with each element having index change +-(.,.) 0,0 0,2 or 1,2.
 * @author Gregory Morse
 */
public class A264133 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264133() {
    super(1, 3, 2, false, new int[] {-1, -2}, new int[] {0, -2}, new int[] {0, 0}, new int[] {0, 2}, new int[] {1, 2});
  }
}
