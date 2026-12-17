package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009657 Expansion of tan(sin(sin(x))).
 * @author Sean A. Irvine
 */
public class A009657 extends EgfSequence {

  /** Construct the sequence. */
  public A009657() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sin(sin(x)))")));
  }
}
