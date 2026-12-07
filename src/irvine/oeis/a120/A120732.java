package irvine.oeis.a120;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A120732 Number of square matrices with nonnegative integer entries and without zero rows or columns such that sum of all entries is equal to n.
 * @author Sean A. Irvine
 */
public class A120732 extends GfSequence {

  /** Construct the sequence. */
  public A120732() {
    super(0, Series.createSum("(1-x)^k * (1 - (1-x)^k)^k", 0));
  }
}

