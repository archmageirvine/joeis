package irvine.oeis.a192;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A192317 G.f.: A(x) = Sum_{n&gt;=0} x^n/(1-x)^A038722(n), where A038722(n) = floor(sqrt(2*n)+1/2)^2 - n + 1.
 * @author Sean A. Irvine
 */
public class A192317 extends GfSequence {

  /** Construct the sequence. */
  public A192317() {
    super(0, SQ.add(SQ.one(), Series.createSum("(x/(1-x))^(k*(k-1)/2+1) * (1/(1-x)^k - x^k)/(1/(1-x) - x)", 1)));
  }
}

