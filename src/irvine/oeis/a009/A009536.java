package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009536 Expansion of sin(x)*cos(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009536 extends EgfSequence {

  /** Construct the sequence. */
  public A009536() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(tanh(x))*sin(x))")));
  }
}
