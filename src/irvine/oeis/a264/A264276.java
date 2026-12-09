package irvine.oeis.a264;

import irvine.oeis.SkewGridDisplacementPermutation;

/**
 * A264276 Number of (5+1)X(n+1) arrays of permutations of 0..n*6+5 with each element having index change +-(.,.) 0,0 1,0 or 1,2.
 * @author Gregory Morse
 */
public class A264276 extends SkewGridDisplacementPermutation {

  /** Construct the sequence. */
  public A264276() {
    super(1, 6, 2, false, -1, new int[] {-1, -2}, new int[] {-1, 0}, new int[] {0, 0}, new int[] {1, 0}, new int[] {1, 2});
  }
}
