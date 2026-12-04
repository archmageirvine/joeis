package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A098132 Number of compositions of n where the smallest part is greater than the number of parts.
 * @author Sean A. Irvine
 */
public class A098132 extends GfSequence {

  /** Construct the sequence. */
  public A098132() {
    super(1, Series.createSum("x^(k*(k+1)) / (1-x)^k.", 0, Functions.SQRT::l));
  }
}

