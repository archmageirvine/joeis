package irvine.oeis.a140;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A140435 Number of new lattice points created at each step in an n X n grid that are not visible.
 * @author Sean A. Irvine
 */
public class A140435 extends GfSequence {

  /** Construct the sequence. */
  public A140435() {
    super(1, SQ.negate(Series.createSum("mu(k) * x^k * (1 + x^k) / (1 - x^k)^2", 2)));
  }
}
