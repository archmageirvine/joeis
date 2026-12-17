package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009563 Expansion of e.g.f. sin(x/cosh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009563 extends EgfSequence {

  /** Construct the sequence. */
  public A009563() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((x/cosh(x)))")));
  }
}
