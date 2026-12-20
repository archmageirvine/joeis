package irvine.oeis.a007;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.gf.EgfSequence;

/**
 * A007447 Logarithm of e.g.f. for primes.
 * @author Sean A. Irvine
 */
public class A007447 extends EgfSequence {

  /** Construct the sequence. */
  public A007447() {
    super(1, RationalSeriesEnum.LOG1P.s(SQ.integrate(Series.createEgf((Sequence) new A000040()))));
  }
}
