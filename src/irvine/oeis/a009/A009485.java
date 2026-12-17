package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009485 Expansion of e.g.f. sin(sin(x)/cosh(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009485 extends EgfSequence {

  /** Construct the sequence. */
  public A009485() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sin(x)/cosh(x)))")));
  }
}
