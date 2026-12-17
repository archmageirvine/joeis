package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009712 Expansion of tan(tanh(sin(x))).
 * @author Sean A. Irvine
 */
public class A009712 extends EgfSequence {

  /** Construct the sequence. */
  public A009712() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tanh(sin(x)))")));
  }
}
