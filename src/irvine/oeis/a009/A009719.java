package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009719 Expansion of tan(tanh(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009719 extends EgfSequence {

  /** Construct the sequence. */
  public A009719() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tanh(x))/cos(x)")));
  }
}
