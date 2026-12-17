package irvine.oeis.a048;

import irvine.oeis.a010.A010839;
import irvine.oeis.a013.A013974;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A048100 Fourier coefficients of T_{16}.
 * @author Sean A. Irvine
 */
public class A048100 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A048100() {
    super(-2, new A013974(), new A010839());
  }
}
