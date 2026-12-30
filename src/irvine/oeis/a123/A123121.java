package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A123121 Length of the n-th Zimin word (A082215(n)).
 * @author Sean A. Irvine
 */
public class A123121 extends GfSequence {

  /** Construct the sequence. */
  public A123121() {
    super(1, SQ.divide(Series.createSum("x^(10^k)", 0, Functions.DIGIT_LENGTH::l), SeriesParser.parse("1-3*x+2*x^2")));
  }
}

