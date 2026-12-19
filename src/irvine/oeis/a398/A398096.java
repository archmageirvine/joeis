package irvine.oeis.a398;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A398096 Number of nonisomorphic n X n symmetric nonnegative integer matrices with each row sum nonzero and at most 2, under row and column permutations.
 * @author Sean A. Irvine
 */
public class A398096 extends GfSequence {

  /** Construct the sequence. */
  public A398096() {
    super(0, SQ.inverse(Series.createProduct("(1 - x^k)^2*(1 - x^(2*k + 1))", 1)));
  }
}
