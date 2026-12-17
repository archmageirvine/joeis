package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009798 E.g.f. tanh(sin(x)*cos(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009798 extends EgfSequence {

  /** Construct the sequence. */
  public A009798() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((sin(x)*cos(x)))")));
  }
}
