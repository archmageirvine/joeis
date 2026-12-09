package irvine.oeis.a264;

import irvine.oeis.GridDisplacementPermutation;

/**
 * A264419 Number of (n+1)X(4+1) arrays of permutations of 0..n*5+4 with each element having directed index change 0,1 2,2 1,0 -1,2 -2,-1 or -1,-1.
 * @author Gregory Morse
 */
public class A264419 extends GridDisplacementPermutation {

  /** Construct the sequence. */
  public A264419() {
    super(1, 5, 2, true, new int[] {-2, -1}, new int[] {-1, -1}, new int[] {-1, 2}, new int[] {0, 1}, new int[] {1, 0}, new int[] {2, 2});
  }
}
