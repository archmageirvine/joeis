package irvine.oeis.a331;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A331330 a(n) is the number of sparse rulers of length n where the length of the first segment is unique.
 * @author Sean A. Irvine
 */
public class A331330 extends GfSequence {

  /** Construct the sequence. */
  public A331330() {
    super(0, Series.createSum("x^k/(1-x/(1-x)+x^k)", 1));
  }
}
