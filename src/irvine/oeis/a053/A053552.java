package irvine.oeis.a053;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A053552 E.g.f. is obtained by reversion of e.g.f. for A053549.
 * @author Sean A. Irvine
 */
public class A053552 extends EgfSequence {

  /** Construct the sequence. */
  public A053552() {
    super(1, SQ.reversion(Series.createEgf(new A053549())));
  }
}
