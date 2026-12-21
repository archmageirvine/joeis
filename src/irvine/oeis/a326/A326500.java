package irvine.oeis.a326;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A326500 Number T(n,k) of colored integer partitions of n using all colors of a k-set such that each block of part i with multiplicity j has a pattern of i*j colors in (weakly) increasing order; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A326500 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A326500() {
    super(Pattern.BLOCK, false);
  }
}
