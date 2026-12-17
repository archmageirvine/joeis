package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009691 Expansion of tan(tan(sinh(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009691 extends EgfSequence {

  /** Construct the sequence. */
  public A009691() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(tan(sinh(x)))")));
  }
}
