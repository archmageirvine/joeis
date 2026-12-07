package irvine.oeis.a157;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A157029 A007318 * A157019.
 * @author Sean A. Irvine
 */
public class A157029 extends GfSequence {

  /** Construct the sequence. */
  public A157029() {
    super(1, Series.createSum("x^k/(1-x)^k / (1 - x^k/(1-x)^k)^k", 1));
  }
}

