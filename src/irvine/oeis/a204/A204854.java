package irvine.oeis.a204;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A204854 G.f.: Sum_{n&gt;=0} x^n * Product_{k=1..n} (1 - x^k) / (1 + x^k).
 * @author Sean A. Irvine
 */
public class A204854 extends GfSequence {

  /** Construct the sequence. */
  public A204854() {
    super(0, SQ.divide(SQ.subtract(SQ.one(), Series.createSum("((-1)^k*2)*x^(k^2)", 1, Functions.SQRT::l)), SQ.onePlusXToTheN(1)));
  }
}

