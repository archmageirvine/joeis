package irvine.oeis.a327;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A327116 Number T(n,k) of colored integer partitions of n using all colors of a k-set such that all parts have different color patterns and a pattern for part i has i colors in (weakly) increasing order; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A327116 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A327116() {
    super(Pattern.DISTINCT, false);
  }
}
