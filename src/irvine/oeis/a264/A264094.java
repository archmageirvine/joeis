package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264094 Number of (5+1) X (n+1) arrays of permutations of 0..n*6+5 with each element having index change +-(.,.) 0,0 0,1 or 2,-2.
 * @author Gregory Morse
 */
public class A264094 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264094() {
    super(1, 6, 2, false, new int[] {-2, 2}, new int[] {0, -1}, new int[] {0, 0}, new int[] {0, 1}, new int[] {2, -2});
  }
}
