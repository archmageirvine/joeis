package irvine.oeis.a322;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A322729 G.f.: Sum_{n&gt;=0} ((1+x)^n - 1 - x)^n / (2 - (1+x)^(n+1))^(n+1).
 * @author Sean A. Irvine
 */
public class A322729 extends GfSequence {

  /** Construct the sequence. */
  public A322729() {
    super(0, Series.createSum("((1+x)^k - 1-x)^k / (2 - (1+x)^(k+1))^(k+1)", 0));
  }
}
