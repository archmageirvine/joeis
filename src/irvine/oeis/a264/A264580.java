package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264580 Number of (n+1)X(5+1) arrays of permutations of 0..n*6+5 with each element having directed index change 1,0 0,-1 1,2 or -1,1.
 * @author Gregory Morse
 */
public class A264580 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264580() {
    super(1, 6, 2, true, new int[] {-1, 1}, new int[] {0, -1}, new int[] {1, 0}, new int[] {1, 2});
  }
}
