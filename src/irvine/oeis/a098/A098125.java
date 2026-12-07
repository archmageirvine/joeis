package irvine.oeis.a098;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A098125 Number of compositions of n where the largest part is less than the number of parts.
 * @author Sean A. Irvine
 */
public class A098125 extends GfSequence {

  /** Construct the sequence. */
  public A098125() {
    super(0, Series.createSum("((x^k-x)/(x-1))^k", 0));
  }
}
