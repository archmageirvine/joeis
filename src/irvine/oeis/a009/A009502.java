package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009502 Expansion of sin(tan(tan(x))).
 * @author Sean A. Irvine
 */
public class A009502 extends EgfSequence {

  /** Construct the sequence. */
  public A009502() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tan(tan(x)))")));
  }
}
