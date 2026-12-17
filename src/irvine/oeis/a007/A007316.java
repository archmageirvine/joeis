package irvine.oeis.a007;

import irvine.oeis.a000.A000111;
import irvine.oeis.gf.SeriesReversionSequence;

/**
 * A007316 Reversion of g.f. for Euler numbers A000111(n-1).
 * @author Sean A. Irvine
 */
public class A007316 extends SeriesReversionSequence {

  /** Construct the sequence. */
  public A007316() {
    super(1, new A000111());
  }
}
