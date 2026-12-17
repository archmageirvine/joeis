package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009619 Expansion of sinh(x)*cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009619 extends EgfSequence {

  /** Construct the sequence. */
  public A009619() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(sin(x))*sinh(x))")));
  }
}
