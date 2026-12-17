package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012181 arctanh(tan(arctanh(x))) = x + (6/3!)*x^3 + (184/5!)*x^5 + 13360/7!*x^7 + ...
 * @author Sean A. Irvine
 */
public class A012181 extends EgfSequence {

  /** Construct the sequence. */
  public A012181() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(tan(atanh(x)))")));
  }
}
