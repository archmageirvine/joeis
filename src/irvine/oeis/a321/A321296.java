package irvine.oeis.a321;

import irvine.oeis.triangle.ColorPatternTriangle;

/**
 * A321296 Number T(n,k) of colored set partitions of [n] where colors of the elements of subsets are in (weakly) increasing order and exactly k colors are used; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A321296 extends ColorPatternTriangle {

  /** Construct the sequence. */
  public A321296() {
    super(Pattern.SET, false);
  }
}
