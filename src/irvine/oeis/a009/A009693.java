package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009693 Expansion of tan(tan(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009693 extends EgfSequence {

  /** Construct the sequence. */
  public A009693() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tan(tanh(x)))")));
  }
}
