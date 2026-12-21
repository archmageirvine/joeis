package irvine.oeis.a309;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A309973 Number T(n,k) of colored integer partitions of n using all colors of a k-set such that parts i have distinct color patterns in arbitrary order and each pattern for a part i has i colors in (weakly) increasing order; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A309973 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A309973() {
    super(Pattern.ORDERED, false);
  }
}
