package irvine.oeis.a251;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A251685 G.f.: Product_{n&gt;=1} [1 + (n+1)*x^n + (n+2)*x^(n+1) + (n+3)*x^(n+2) + (n+4)*x^(n+3) +...].
 * @author Sean A. Irvine
 */
public class A251685 extends GfSequence {

  /** Construct the sequence. */
  public A251685() {
    super(0, Series.createProduct("1 + ((k+1)*x^k - k*x^(k+1))/(1-x)^2", 1));
  }
}
