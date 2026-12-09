package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A290003 G.f.: A(x) = Sum_{n=-oo..+oo} (x - x^n)^n.
 * @author Sean A. Irvine
 */
public class A290003 extends GfSequence {

  /** Construct the sequence. */
  public A290003() {
    super(0, SQ.add(SQ.one(), Series.createSum("x^k*(1 - x^(k-1))^k + (-x)^(k^2)/(1 - x^(k+1))^k", 1)));
  }
}
