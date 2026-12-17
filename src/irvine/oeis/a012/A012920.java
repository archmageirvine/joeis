package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012920 arctanh(arcsin(x)+sin(x))=2*x+16/3!*x^3+778/5!*x^5+94064/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012920 extends EgfSequence {

  /** Construct the sequence. */
  public A012920() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((asin(x)+sin(x)))")));
  }
}
