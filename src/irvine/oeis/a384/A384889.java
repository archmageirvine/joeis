package irvine.oeis.a384;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A384889 Number of subsets of {1..n} with all equal lengths of maximal anti-runs (increasing by more than 1).
 * @author Sean A. Irvine
 */
public class A384889 extends GfSequence {

  /** Construct the sequence. */
  public A384889() {
    super(0, SQ.divide(SQ.add(Series.createSum("1/(1-x^(2*k-1)/(1-x)^(k-1))-1", 1), SQ.oneMinusXToTheN(1)), SQ.square(SQ.oneMinusXToTheN(1))));
  }
}
