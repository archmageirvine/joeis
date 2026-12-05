package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A098133 Number of compositions of n in which the smallest part is equal to the number of parts.
 * @author Sean A. Irvine
 */
public class A098133 extends GfSequence {

  /** Construct the sequence. */
  public A098133() {
    super(1, Series.createSum("(x^(k^2) - x^(k*(k+1)))/(1-x)^k", 1, Functions.SQRT::l));
  }
}

