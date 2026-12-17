package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012059 arctanh(sin(arctanh(x))) = x + (3/3!)*x^3 + (49/5!)*x^5 + (1915/7!)*x^7 + (136225/9!)*x^9 + ...
 * @author Sean A. Irvine
 */
public class A012059 extends EgfSequence {

  /** Construct the sequence. */
  public A012059() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(sin(atanh(x)))")));
  }
}
