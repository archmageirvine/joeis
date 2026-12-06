package irvine.oeis.a191;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A191829 a(n) = Sum_{i+j+k=n, i,j,k &gt;= 1} tau(i)*tau(j)*tau(k), where tau() = A000005().
 * @author Sean A. Irvine
 */
public class A191829 extends GfSequence {

  /** Construct the sequence. */
  public A191829() {
    super(1, SQ.pow(Series.createSum("x^k/(1 - x^k)", 1), 3));
  }
}

