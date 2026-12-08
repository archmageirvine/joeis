package irvine.oeis.a279;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A279496 Number of square pyramidal numbers dividing n.
 * @author Sean A. Irvine
 */
public class A279496 extends GfSequence {

  /** Construct the sequence. */
  public A279496() {
    super(1, Series.createSum("x^(k*(k+1)*(2*k+1)/6)/(1-x^(k*(k+1)*(2*k+1)/6))", 1));
  }
}

