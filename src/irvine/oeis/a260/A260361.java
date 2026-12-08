package irvine.oeis.a260;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A260361 G.f.: Sum_{n=-oo..+oo} x^n * (1 + x^n)^n, an even function.
 * @author Sean A. Irvine
 */
public class A260361 extends GfSequence {

  /** Construct the sequence. */
  public A260361() {
    super(0, 2, SQ.add(SQ.monomial(Q.TWO, 0), Series.createSum("(x^((k^2)-k))*((1+x^k)^k + (1-x^k)^k) / (1-x^(2*k))^k", 1)));
  }
}

