package irvine.oeis.a092;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A092543 Table below read by antidiagonals alternately upwards and downwards.
 * @author Sean A. Irvine
 */
public class A092543 extends GfSequence {

  /** Construct the sequence. */
  public A092543() {
    super(1, SQ.divide(Series.createSum("x^(2*k^2+k+1)*(1-x^(2*k+2))^2", 0), SQ.square(SQ.oneMinusXToTheN(1))));
  }
}
