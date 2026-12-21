package irvine.oeis.a326;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A326616 Number T(n,k) of colored integer partitions of n using all colors of a k-set such that each block of part i with multiplicity j has a pattern of i*j distinct colors in increasing order; triangle T(n,k), n&gt;=0, A185283(n)&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A326616 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A326616() {
    super(Pattern.STRICT_BLOCK, false);
  }
}
