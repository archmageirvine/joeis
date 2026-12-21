package irvine.oeis.a327;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A327117 Number T(n,k) of colored integer partitions of n using all colors of a k-set such that a color pattern for part i has i distinct colors in increasing order; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A327117 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A327117() {
    super(Pattern.MULTISET, false);
  }
}
