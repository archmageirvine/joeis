package irvine.oeis.a171;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A171682 Number of compositions of n with the smallest part in the first position.
 * @author Sean A. Irvine
 */
public class A171682 extends GfSequence {

  /** Construct the sequence. */
  public A171682() {
    super(1, SQ.multiply(Series.createSum("x^k/(1-x-x^k)", 1), SQ.oneMinusXToTheN(1)));
  }
}

