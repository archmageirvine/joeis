package irvine.oeis.a132;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A132061 Alternating row sums of triangle A132056 (S2(8), Stirling2 generalization).
 * @author Georg Fischer
 */
public class A132061 extends EgfSequence {

  /** Construct the sequence. */
  public A132061() {
    super(0, SQ.diff(SeriesParser.parse("1-exp(1-exp(-log(1-7*x)/7))")));
  }
}
