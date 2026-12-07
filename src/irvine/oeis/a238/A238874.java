package irvine.oeis.a238;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A238874 Strictly superdiagonal compositions: compositions (p1, p2, p3, ...) of n such that pi &gt; i.
 * @author Sean A. Irvine
 */
public class A238874 extends GfSequence {

  /** Construct the sequence. */
  public A238874() {
    super(0, Series.createSum("x^(k*(k+3)/2) / (1-x)^k", 0));
  }
}

