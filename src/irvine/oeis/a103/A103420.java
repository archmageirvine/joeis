package irvine.oeis.a103;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A103420 Number of compositions of n in which the least part is even.
 * @author Sean A. Irvine
 */
public class A103420 extends GfSequence {

  /** Construct the sequence. */
  public A103420() {
    super(1, Series.createSum("x^(2*k)/((1-x)^k*(1+x^k))", 1, k -> k / 2));
  }
}

