package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009634 E.g.f. tan(x*cosh(x)), zeros omitted.
 * @author Sean A. Irvine
 */
public class A009634 extends EgfSequence {

  /** Construct the sequence. */
  public A009634() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((x*cosh(x)))")));
  }
}
