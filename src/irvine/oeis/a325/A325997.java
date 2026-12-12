package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A325997 G.f.: Sum_{n&gt;=0} (n+1) * (x + x^n)^n.
 * @author Sean A. Irvine
 */
public class A325997 extends GfSequence {

  /** Construct the sequence. */
  public A325997() {
    super(0, Series.createSum("(k+1) * x^(k^2) / (1 - x^(k+1))^(k+2)", 0, Functions.SQRT::l));
  }
}
