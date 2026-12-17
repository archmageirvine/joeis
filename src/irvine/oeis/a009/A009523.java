package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009523 Expansion of sin(tanh(x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009523 extends EgfSequence {

  /** Construct the sequence. */
  public A009523() {
    super(0, 2, SQ.diff(SeriesParser.parse("(sin(tanh(x))*cos(x))")));
  }
}
