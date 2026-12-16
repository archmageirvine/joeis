package irvine.oeis.a181;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A181649 An INVERT sequence for A010054.
 * @author Sean A. Irvine
 */
public class A181649 extends GfSequence {

  /** Construct the sequence. */
  public A181649() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), SQ.shift(Series.createProduct("(1 - x^(2*k))/(1-x^(2*k-1))", 1), 1))));
  }
}
