package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009526 Expansion of sin(tanh(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009526 extends EgfSequence {

  /** Construct the sequence. */
  public A009526() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tanh(x))/cos(x)")));
  }
}
