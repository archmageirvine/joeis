package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370764 a(n) = 4^n * [x^n] Product_{k&gt;=1} ((1 + 2^(k+1)*x^k) * (1 + 2^(k-1)*x^k))^(1/2).
 * @author Sean A. Irvine
 */
public class A370764 extends GfSequence {

  /** Construct the sequence. */
  public A370764() {
    super(0, SQ.sqrt(Series.createProduct("(1 + 2^(3*k+1)*x^k) * (1 + 2^(3*k-1)*x^k)", 1)));
  }
}
