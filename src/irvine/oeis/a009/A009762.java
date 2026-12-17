package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009762 Expansion of tan(x)/cosh(tan(x)).
 * @author Sean A. Irvine
 */
public class A009762 extends EgfSequence {

  /** Construct the sequence. */
  public A009762() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(x)/cosh(tan(x))")));
  }
}
