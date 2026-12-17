package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012190 Expansion of e.g.f. tanh(arctan(sin(x))), odd powers only.
 * @author Sean A. Irvine
 */
public class A012190 extends EgfSequence {

  /** Construct the sequence. */
  public A012190() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(atan(sin(x)))")));
  }
}
