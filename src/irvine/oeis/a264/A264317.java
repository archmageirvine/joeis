package irvine.oeis.a264;

import irvine.oeis.SkewGridDisplacementPermutation;

/**
 * A264317 Number of (4+1) X (n+1) arrays of permutations of 0..n*5+4 with each element having directed index change 0,0 0,1 1,0 -1,-2 or 0,2.
 * @author Gregory Morse
 */
public class A264317 extends SkewGridDisplacementPermutation {

  /** Construct the sequence. */
  public A264317() {
    super(1, 5, 2, false, -1, new int[] {-1, -2}, new int[] {0, 0}, new int[] {0, 1}, new int[] {0, 2}, new int[] {1, 0});
  }
}
