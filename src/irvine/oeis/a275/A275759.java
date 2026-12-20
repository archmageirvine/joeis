package irvine.oeis.a275;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A275759 E.g.f. satisfies: A(x)^A(-x) = exp(2*x) * A(-x)^A(x).
 * @author Georg Fischer
 */
public class A275759 extends EgfSequence {

  /** Construct the sequence. */
  public A275759() {
    super(0, SQ.add(SQ.one(), SQ.reversion(SeriesParser.parse("((1-x)*log(1+x)-(1+x)*log(1-x))/2"))));
  }
}
