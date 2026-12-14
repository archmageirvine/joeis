package irvine.oeis.a374;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A374951 a(n) = Sum_{i+j+k=n, i,j,k &gt;= 1} sigma(i) * sigma(j) * sigma(k).
 * @author Sean A. Irvine
 */
public class A374951 extends GfSequence {

  /** Construct the sequence. */
  public A374951() {
    super(1, SQ.pow(Series.createSum("k * x^k/(1 - x^k)", 1), 3));
  }
}

