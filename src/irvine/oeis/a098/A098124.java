package irvine.oeis.a098;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A098124 Number of compositions of n in which the largest part is equal to the number of parts.
 * @author Sean A. Irvine
 */
public class A098124 extends GfSequence {

  /** Construct the sequence. */
  public A098124() {
    super(0, Series.createSum("((x^(k+1)-x)^k - (x^k-x)^k)/(x-1)^k", 0));
  }
}
