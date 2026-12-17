package irvine.oeis.a007;

import irvine.oeis.a000.A000110;
import irvine.oeis.gf.SeriesReversionSequence;

/**
 * A007311 Reversion of o.g.f. for Bell numbers (A000110) omitting a(0)=1.
 * @author Sean A. Irvine
 */
public class A007311 extends SeriesReversionSequence {

  /** Construct the sequence. */
  public A007311() {
    super(1, new A000110().skip());
  }
}
