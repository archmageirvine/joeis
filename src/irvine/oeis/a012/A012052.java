package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012052 sin(sin(arctanh(x)))=x-4/5!*x^5-136/7!*x^7-7408/9!*x^9-644416/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012052 extends EgfSequence {

  /** Construct the sequence. */
  public A012052() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(sin(atanh(x)))")));
  }
}
