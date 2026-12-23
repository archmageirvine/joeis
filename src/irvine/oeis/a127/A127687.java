package irvine.oeis.a127;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A127687 Number of unlabeled maximal independent sets in the n-cycle graph.
 * @author Sean A. Irvine
 */
public class A127687 extends GfSequence {

  /** Construct the sequence. */
  public A127687() {
    super(1, Series.createSum("(phi(k)/k) * log( 1/(1-(x^(2*k)+x^(3*k))))", 1));
  }
}
