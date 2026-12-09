package irvine.oeis.a264;

import irvine.oeis.SkewGridDisplacementPermutation;

/**
 * A264488 Number of (n+1)X(5+1) arrays of permutations of 0..n*6+5 with each element having directed index change 2,-1 1,0 2,1 0,-1 -2,-2 or -1,0.
 * @author Gregory Morse
 */
public class A264488 extends SkewGridDisplacementPermutation {

  /** Construct the sequence. */
  public A264488() {
    super(1, 6, 2, true, -1, new int[] {-2, -2}, new int[] {-1, 0}, new int[] {0, -1}, new int[] {1, 0}, new int[] {2, -1}, new int[] {2, 1});
  }
}
