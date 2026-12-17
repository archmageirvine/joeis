package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009841 Expansion of tanh(x)/cos(tan(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009841 extends EgfSequence {

  /** Construct the sequence. */
  public A009841() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tanh(x)/cos(tan(x))")));
  }
}
