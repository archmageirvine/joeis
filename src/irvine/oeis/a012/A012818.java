package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012818 arctanh(sec(x)*sinh(x))=x+6/3!*x^3+140/5!*x^5+8456/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012818 extends EgfSequence {

  /** Construct the sequence. */
  public A012818() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sec(x)*sinh(x)))")));
  }
}
