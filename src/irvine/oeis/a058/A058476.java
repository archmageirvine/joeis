package irvine.oeis.a058;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000311;
import irvine.oeis.gf.EgfSequence;

/**
 * A058476 Total number of multiple edges in all essentially parallel series-parallel networks with n labeled edges, multiple edges allowed.
 * @author Sean A. Irvine
 */
public class A058476 extends EgfSequence {

  /** Construct the sequence. */
  public A058476() {
    super(0, SQ.multiply(SeriesParser.parse("exp(-x)-1+x"), SQ.diff(Series.createEgf((Sequence) new A000311()))));
  }
}
