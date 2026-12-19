package irvine.oeis.a402;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A402978 Coefficients in the q-expansion of Product_{k&gt;=1} (1 - q^k)^168.
 * @author Sean A. Irvine
 */
public class A402978 extends GfSequence {

  /** Construct the sequence. */
  public A402978() {
    super(0, SQ.pow(Series.createProduct("1 - x^k", 1), 168));
  }
}
