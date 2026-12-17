package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009793 Expansion of tanh(sin(x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009793 extends EgfSequence {

  /** Construct the sequence. */
  public A009793() {
    super(0, 2, SQ.diff(SeriesParser.parse("(tanh(sin(x))*cos(x))")));
  }
}
