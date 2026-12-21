package irvine.oeis.a326;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A326617 Number T(n,k) of colored integer partitions of n using all colors of a k-set such that each block of part i with multiplicity j has a pattern of i*j distinct colors in increasing order; triangle T(n,k), k&gt;=0, k&lt;=n&lt;=A024916(k), read by columns.
 * @author Gregory Morse
 */
public class A326617 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A326617() {
    super(Pattern.STRICT_BLOCK, true);
  }
}
