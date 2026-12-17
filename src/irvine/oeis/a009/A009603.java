package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009603 Expansion of sinh(tan(tan(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009603 extends EgfSequence {

  /** Construct the sequence. */
  public A009603() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(tan(tan(x)))")));
  }
}
