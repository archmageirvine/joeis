package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A098131 Number of compositions of n where the smallest part is greater than or equal to the number of parts.
 * @author Sean A. Irvine
 */
public class A098131 extends GfSequence {

  /** Construct the sequence. */
  public A098131() {
    super(0, Series.createSum("x^(k^2)/(1-x)^k", 0, Functions.SQRT::l));
  }
}

