package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009765 Expansion of tan(x/cos(x)).
 * @author Sean A. Irvine
 */
public class A009765 extends EgfSequence {

  /** Construct the sequence. */
  public A009765() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((x/cos(x)))")));
  }
}
