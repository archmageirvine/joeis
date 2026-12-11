package irvine.oeis.a320;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A320999 Related to the enumeration of pseudo-square convex polyominoes by semiperimeter.
 * @author Sean A. Irvine
 */
public class A320999 extends GfSequence {

  /** Construct the sequence. */
  public A320999() {
    super(6, Series.createSum("k*x^(3*(k+1))/(1-x^(k+1))^2", 1, k -> k / 3));
  }
}
