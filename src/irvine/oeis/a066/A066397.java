package irvine.oeis.a066;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000984;
import irvine.oeis.gf.EgfSequence;

/**
 * A066397 Reversion of 1 / sqrt(1 - 4*x) (the o.g.f. for the central binomial coefficients A000984) as if it were an e.g.f.
 * @author Sean A. Irvine
 */
public class A066397 extends EgfSequence {

  /** Construct the sequence. */
  public A066397() {
    super(0, SQ.diff(SQ.reversion(SQ.integrate(Series.createEgf((Sequence) new A000984())))));
  }
}
