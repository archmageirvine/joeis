package irvine.oeis.a093;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A093615 E.g.f. equals the ratio of two power series, each with triangular exponents of x.
 * @author Sean A. Irvine
 */
public class A093615 extends EgfSequence {

  /** Construct the sequence. */
  public A093615() {
    super(0, SQ.divide(Series.createSum("x^(k*(k+1)/2+1)/factorial(k*(k+1)/2+1)", 0), Series.createSum("x^(k*(k+1)/2)/factorial(k*(k+1)/2)", 0)));
  }
}
