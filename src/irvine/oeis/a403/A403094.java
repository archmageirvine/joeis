package irvine.oeis.a403;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A403094 Expansion of Product_{k&gt;=1} (1 - x^(2*k))*(1 - x^(3*k))/(1 - x^(6*k)).
 * @author Sean A. Irvine
 */
public class A403094 extends GfSequence {

  /** Construct the sequence. */
  public A403094() {
    super(0, Series.createProduct("(1 - x^(2*k))*(1 - x^(3*k))/(1 - x^(6*k))", 1));
  }
}
