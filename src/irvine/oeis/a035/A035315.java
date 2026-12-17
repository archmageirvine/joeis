package irvine.oeis.a035;

import irvine.oeis.a000.A000594;
import irvine.oeis.a004.A004009;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A035315 Fourier coefficients of T_{10}.
 * @author Sean A. Irvine
 */
public class A035315 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A035315() {
    super(-1, new A004009(), new A000594());
  }
}
