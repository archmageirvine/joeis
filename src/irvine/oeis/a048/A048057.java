package irvine.oeis.a048;

import irvine.oeis.a010.A010839;
import irvine.oeis.a058.A058550;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A048057 Fourier coefficients of T_{12}.
 * @author Sean A. Irvine
 */
public class A048057 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A048057() {
    super(-2, new A058550(), new A010839());
  }
}
