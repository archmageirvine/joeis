package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009521 Expansion of sin(tanh(tan(x))).
 * @author Sean A. Irvine
 */
public class A009521 extends EgfSequence {

  /** Construct the sequence. */
  public A009521() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tanh(tan(x)))")));
  }
}
