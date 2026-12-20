package irvine.oeis.a047;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A047864 Number of labeled bipartite graphs with n nodes.
 * @author Sean A. Irvine
 */
public class A047864 extends EgfSequence {

  /** Construct the sequence. */
  public A047864() {
    super(0, SQ.sqrt(Series.createEgf(new A047863())));
  }
}
