package irvine.oeis.a300;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A300446 Expansion of Product_{k&gt;0} (Sum_{m&gt;=0} x^(k*m^2)).
 * @author Sean A. Irvine
 */
public class A300446 extends GfSequence {

  /** Construct the sequence. */
  public A300446() {
    super(0, Series.createProduct("(theta3(x^k) + 1)/2", 1));
  }
}
