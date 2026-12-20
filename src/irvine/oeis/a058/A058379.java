package irvine.oeis.a058;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000311;
import irvine.oeis.gf.EgfSequence;

/**
 * A058379 Essentially parallel series-parallel networks with n labeled edges, multiple edges not allowed.
 * @author Sean A. Irvine
 */
public class A058379 extends EgfSequence {

  /** Construct the sequence. */
  public A058379() {
    super(0, SQ.substitute(Series.createEgf((Sequence) new A000311()), SeriesParser.parse("log(1+x)")));
  }
}
