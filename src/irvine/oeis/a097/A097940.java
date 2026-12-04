package irvine.oeis.a097;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A097940 Sum of smallest parts (counted with multiplicity) of all compositions of n.
 * @author Sean A. Irvine
 */
public class A097940 extends GfSequence {

  /** Construct the sequence. */
  public A097940() {
    super(1, SQ.multiply(Series.createSum("k*x^k/(1-x-x^k)^2", 0), SQ.square(SQ.oneMinusXToTheN(1))));
  }
}
