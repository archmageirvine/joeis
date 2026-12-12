package irvine.oeis.a329;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A329162 a(n) = Sum_{k&lt;n} ((2^n-1) mod (2^k-1)).
 * @author Sean A. Irvine
 */
public class A329162 extends GfSequence {

  /** Construct the sequence. */
  public A329162() {
    super(1, Series.createSum("((2^k-2)*x^(2*k+1)+(1-2^k)*x^(2*k)+x^(k+1))/((1-x^k)*(1-x)*(1-2*x))", 1));
  }
}
