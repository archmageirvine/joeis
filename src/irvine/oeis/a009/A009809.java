package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009809 Expansion of tanh(tan(x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009809 extends EgfSequence {

  /** Construct the sequence. */
  public A009809() {
    super(0, 2, SQ.diff(SeriesParser.parse("(tanh(tan(x))*cos(x))")));
  }
}
