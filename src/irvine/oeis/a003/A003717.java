package irvine.oeis.a003;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A003717 Expansion of e.g.f. sin(tanh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A003717 extends EgfSequence {

  /** Construct the sequence. */
  public A003717() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tanh(x))")));
  }
}
