package irvine.oeis.a007;

import irvine.oeis.a000.A000364;
import irvine.oeis.gf.SeriesReversionSequence;

/**
 * A007313 Reversion of g.f. for Euler (secant) numbers A000364.
 * @author Sean A. Irvine
 */
public class A007313 extends SeriesReversionSequence {

  /** Construct the sequence. */
  public A007313() {
    super(1, new A000364());
  }
}
