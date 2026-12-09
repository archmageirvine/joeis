package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264198 Number of (4+1)X(n+1) arrays of permutations of 0..n*5+4 with each element having index change +-(.,.) 0,0 0,2 or 2,1.
 * @author Gregory Morse
 */
public class A264198 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264198() {
    super(1, 5, 2, false, new int[] {-2, -1}, new int[] {0, -2}, new int[] {0, 0}, new int[] {0, 2}, new int[] {2, 1});
  }
}
