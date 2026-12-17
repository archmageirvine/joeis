package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A244643 Number of cells with state 1 at n-th stage in some 2D reversible second order cellular automata (see comments for precise definition).
 * @author Sean A. Irvine
 */
public class A244643 extends GfSequence {

  /** Construct the sequence. */
  public A244643() {
    super(-1, Series.createProduct("1 + 4*x^(2^k) + x^(2^(k+1))", 0, k -> Functions.DIGIT_LENGTH.l(2, k)));
  }
}
