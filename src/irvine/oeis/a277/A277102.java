package irvine.oeis.a277;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A277102 Number of partitions of n containing no part i of multiplicity i-1.
 * @author Sean A. Irvine
 */
public class A277102 extends GfSequence {

  /** Construct the sequence. */
  public A277102() {
    super(0, SQ.divide(Series.createProduct("1/(1-x^(k+1)) - x^(k*(k+1))", 1), SQ.oneMinusXToTheN(1)));
  }
}
