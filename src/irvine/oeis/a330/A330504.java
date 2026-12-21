package irvine.oeis.a330;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A330504 Expansion of e.g.f. Sum_{k&gt;=1} tanh(x^k).
 * @author Sean A. Irvine
 */
public class A330504 extends EgfSequence {

  /** Construct the sequence. */
  public A330504() {
    super(1, Series.createSum("(exp(2*x^k) - 1) / (exp(2*x^k) + 1)", 1));
  }
}
