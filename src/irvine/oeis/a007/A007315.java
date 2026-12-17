package irvine.oeis.a007;

import irvine.oeis.a000.A000055;
import irvine.oeis.gf.SeriesReversionSequence;

/**
 * A007315 Reversion of g.f. (beginning with constant term) for number of trees with n nodes.
 * @author Sean A. Irvine
 */
public class A007315 extends SeriesReversionSequence {

  /** Construct the sequence. */
  public A007315() {
    super(1, new A000055());
  }
}
