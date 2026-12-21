package irvine.oeis.a326;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A326914 Number T(n,k) of colored integer partitions of n using all colors of a k-set such that all parts have different color patterns and a pattern for part i has i distinct colors in increasing order; triangle T(n,k), n&gt;=0, min(j:A001787(j)&gt;=n)&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A326914 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A326914() {
    super(Pattern.STRICT_DISTINCT, false);
  }
}
