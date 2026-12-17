package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009674 Expansion of tan(sin(x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009674 extends EgfSequence {

  /** Construct the sequence. */
  public A009674() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sin(x)/cosh(x)))")));
  }
}
