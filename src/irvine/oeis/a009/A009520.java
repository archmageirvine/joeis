package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009520 Expansion of sin(tanh(sin(x))).
 * @author Sean A. Irvine
 */
public class A009520 extends EgfSequence {

  /** Construct the sequence. */
  public A009520() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tanh(sin(x)))")));
  }
}
