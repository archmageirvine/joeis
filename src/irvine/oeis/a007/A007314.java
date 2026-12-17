package irvine.oeis.a007;

import irvine.oeis.a000.A000182;
import irvine.oeis.gf.SeriesReversionSequence;

/**
 * A007314 Reversion of o.g.f. for tangent numbers.
 * @author Sean A. Irvine
 */
public class A007314 extends SeriesReversionSequence {

  /** Construct the sequence. */
  public A007314() {
    super(1, new A000182());
  }
}
