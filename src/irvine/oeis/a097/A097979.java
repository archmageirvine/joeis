package irvine.oeis.a097;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A097979 Total number of largest parts in all compositions of n.
 * @author Sean A. Irvine
 */
public class A097979 extends GfSequence {

  /** Construct the sequence. */
  public A097979() {
    super(1, SQ.multiply(Series.createSum("x^k/(1-2*x+x^(k+1))^2", 0), SQ.square(SQ.oneMinusXToTheN(1))));
  }
}
