package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264112 Number of (2+1)X(n+1) arrays of permutations of 0..n*3+2 with each element having index change +-(.,.) 0,0 0,2 or 1,1.
 * @author Gregory Morse
 */
public class A264112 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264112() {
    super(1, 3, 2, false, new int[] {-1, -1}, new int[] {0, -2}, new int[] {0, 0}, new int[] {0, 2}, new int[] {1, 1});
  }
}
