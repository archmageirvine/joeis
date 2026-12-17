package irvine.oeis.a048;

import irvine.oeis.a010.A010839;
import irvine.oeis.a013.A013973;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A048110 Fourier coefficients of T_{20}.
 * @author Sean A. Irvine
 */
public class A048110 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A048110() {
    super(-2, new A013973(), new A010839());
  }
}
