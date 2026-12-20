package irvine.oeis.a001;

import irvine.math.q.Q;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A001495 Number of symmetric 0-1 (n+1) X (n+1) matrices with row sums 2 and first row starting 1,1 for n &gt; 0, a(0)=1.
 * @author Sean A. Irvine
 */
public class A001495 extends EgfSequence {

  /** Construct the sequence. */
  public A001495() {
    super(0, SQ.integrate(SeriesParser.parse("exp((-2*x+3*x^2+x^3)/(4-4*x))/sqrt((1-x)^3)"), Q.ONE));
  }
}
