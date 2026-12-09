package irvine.oeis.a264;

import irvine.oeis.SkewGridDisplacementPermutation;

/**
 * A264487 Number of (n+1) X (4+1) arrays of permutations of 0..n*5+4 with each element having directed index change 2,-1 1,0 2,1 0,-1 -2,-2 or -1,0.
 * @author Gregory Morse
 */
public class A264487 extends SkewGridDisplacementPermutation {

  /** Construct the sequence. */
  public A264487() {
    super(1, 5, 2, true, -1, new int[] {-2, -2}, new int[] {-1, 0}, new int[] {0, -1}, new int[] {1, 0}, new int[] {2, -1}, new int[] {2, 1});
  }
}
