package irvine.oeis.a064;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a000.A000081;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A064782 Number of partially labeled rooted trees with n nodes (6 of which are labeled).
 * @author Sean A. Irvine
 */
public class A064782 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A064782() {
    super(6, SQ.substitute(SeriesParser.parse("(7776-14543*x+11758*x^2-5126*x^3+1200*x^4-120*x^5)*x^6/(1-x)^11"), Series.create(new A000081())));
  }
}
