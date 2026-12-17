package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009668 Expansion of tan(sin(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009668 extends EgfSequence {

  /** Construct the sequence. */
  public A009668() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sin(x))/cos(x)")));
  }
}
