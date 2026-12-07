package irvine.oeis.a097;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A097976 Sum of largest parts (counted with multiplicity) in all compositions of n.
 * @author Sean A. Irvine
 */
public class A097976 extends GfSequence {

  /** Construct the sequence. */
  public A097976() {
    super(1, SQ.multiply(Series.createSum("k*x^k/(1 - 2*x + x^(k+1))^2", 0), SQ.square(SQ.oneMinusXToTheN(1))));
  }
}
