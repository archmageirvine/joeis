package irvine.oeis.a092;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A092085 Alternating row sums of triangle A092082 (S2(7) Stirling2 generalization).
 * @author Georg Fischer
 */
public class A092085 extends EgfSequence {

  /** Construct the sequence. */
  public A092085() {
    super(0, SQ.diff(SeriesParser.parse("1-exp(1-exp(-log(1-6*x)/6))")));
  }
}
