package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009791 E.g.f. tanh(sin(sin(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009791 extends EgfSequence {

  /** Construct the sequence. */
  public A009791() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(sin(sin(x)))")));
  }
}
