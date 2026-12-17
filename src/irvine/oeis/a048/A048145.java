package irvine.oeis.a048;

import irvine.oeis.a004.A004009;
import irvine.oeis.a010.A010839;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A048145 Fourier coefficients of T_{22}.
 * @author Sean A. Irvine
 */
public class A048145 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A048145() {
    super(-2, new A004009(), new A010839());
  }
}
