package irvine.oeis.a326;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A326962 Number T(n,k) of colored integer partitions of n using all colors of a k-set such that all parts have different color patterns and a pattern for part i has i distinct colors in increasing order; triangle T(n,k), k&gt;=0, k&lt;=n&lt;=k*2^(k-1), read by columns.
 * @author Gregory Morse
 */
public class A326962 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A326962() {
    super(Pattern.STRICT_DISTINCT, true);
  }
}
