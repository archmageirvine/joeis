package irvine.oeis.a035;

import irvine.oeis.a000.A000594;
import irvine.oeis.a013.A013973;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A035314 Fourier coefficients of T_8.
 * @author Sean A. Irvine
 */
public class A035314 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A035314() {
    super(-1, new A013973(), new A000594());
  }
}
