package irvine.oeis.a292;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A087707
 * @author Sean A. Irvine
 */
public class A292526 extends GfSequence {

  /** Construct the sequence. */
  public A292526() {
    super(0, Series.createSum("((-1)^(k+1)) * x^(k^2) * (1 - x^(2*k-1)) / (1 + x^(2*k-1))^2", 1));
  }
}
