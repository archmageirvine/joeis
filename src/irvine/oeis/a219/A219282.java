package irvine.oeis.a219;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A219282 Number of superdiagonal bargraphs with area n.
 * @author Sean A. Irvine
 */
public class A219282 extends GfSequence {

  /** Construct the sequence. */
  public A219282() {
    super(0, Series.createSum("x^(k*(k+1)/2) / (1-x)^k", 0));
  }
}

