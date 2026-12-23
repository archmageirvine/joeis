package irvine.oeis.a123;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A123707 a(n) = Sum_{k=1..n} A123706(n,k)*2^(k-1).
 * @author Sean A. Irvine
 */
public class A123707 extends GfSequence {

  /** Construct the sequence. */
  public A123707() {
    super(1, Series.createSum("mu(k) * x^k * (1 - x^k) / (1 - 2*x^k)", 1));
  }
}
