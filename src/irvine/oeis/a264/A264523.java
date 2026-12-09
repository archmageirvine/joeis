package irvine.oeis.a264;

import irvine.oeis.SkewGridDisplacementPermutation;

/**
 * A264523 Number of (5+1) X (n+1) arrays of permutations of 0..n*6+5 with each element having directed index change -1,0 0,2 -1,-2 or 1,0.
 * @author Gregory Morse
 */
public class A264523 extends SkewGridDisplacementPermutation {

  /** Construct the sequence. */
  public A264523() {
    super(1, 6, 2, false, -1, new int[] {-1, -2}, new int[] {-1, 0}, new int[] {0, 2}, new int[] {1, 0});
  }
}
