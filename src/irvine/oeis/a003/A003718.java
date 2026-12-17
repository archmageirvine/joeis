package irvine.oeis.a003;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A003718 E.g.f. tan(tan(x)), zeros omitted.
 * @author Sean A. Irvine
 */
public class A003718 extends EgfSequence {

  /** Construct the sequence. */
  public A003718() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tan(x))")));
  }
}
