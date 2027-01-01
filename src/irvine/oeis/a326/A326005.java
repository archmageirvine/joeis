package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A326005 G.f.: Sum_{n&gt;=0} (n+1)*(n+2)*(n+3)*(n+4)/4! * x^n * (1 + x^n)^n.
 * @author Gregory Morse
 */
public class A326005 extends GfSequence {

  /** Construct the sequence. */
  public A326005() {
    super(0, Series.createSum("(k+1)*(k+2)*(k+3)*(k+4)/24*x^k*(1+x^k)^k", 0));
  }
}
