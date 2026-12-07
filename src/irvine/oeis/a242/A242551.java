package irvine.oeis.a242;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A242551 Number of n-length words on infinite alphabet {1,2,...} such that the maximal runs of consecutive equal integers have lengths that are at least as great as the integer.
 * @author Sean A. Irvine
 */
public class A242551 extends GfSequence {

  /** Construct the sequence. */
  public A242551() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), Series.createSum("x^k/(1 - x + x^k)", 1))));
  }
}

