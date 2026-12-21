package irvine.oeis.a330;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A330512 Expansion of e.g.f. Sum_{k&gt;=1} arcsinh(x^k).
 * @author Sean A. Irvine
 */
public class A330512 extends EgfSequence {

  /** Construct the sequence. */
  public A330512() {
    super(1, Series.createSum("log(x^k + sqrt(1 + x^(2*k)))", 1));
  }
}
