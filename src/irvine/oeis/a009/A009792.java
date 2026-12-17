package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009792 Expansion of tanh(sin(tan(x))).
 * @author Sean A. Irvine
 */
public class A009792 extends EgfSequence {

  /** Construct the sequence. */
  public A009792() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(sin(tan(x)))")));
  }
}
