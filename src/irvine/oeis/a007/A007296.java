package irvine.oeis.a007;

import irvine.oeis.a000.A000040;
import irvine.oeis.gf.SeriesReversionSequence;

/**
 * A007296 Reversion of (1 + g.f. for primes).
 * @author Sean A. Irvine
 */
public class A007296 extends SeriesReversionSequence {

  /** Construct the sequence. */
  public A007296() {
    super(1, new A000040().prepend(1));
  }
}
