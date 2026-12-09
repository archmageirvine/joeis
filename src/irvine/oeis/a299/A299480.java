package irvine.oeis.a299;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A087707
 * @author Sean A. Irvine
 */
public class A299480 extends GfSequence {

  /** Construct the sequence. */
  public A299480() {
    super(1, Series.createSum("(x^(2*k-1) + x^(4*k))/(1-x^(4*k))", 1));
  }
}
