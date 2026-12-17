package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009660 Expansion of tan(sin(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009660 extends EgfSequence {

  /** Construct the sequence. */
  public A009660() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sin(tanh(x)))")));
  }
}
