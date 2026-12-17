package irvine.oeis.a048;

import irvine.oeis.a008.A008410;
import irvine.oeis.a010.A010839;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A048101 Fourier coefficients of T_{18}.
 * @author Sean A. Irvine
 */
public class A048101 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A048101() {
    super(-2, new A008410(), new A010839());
  }
}
