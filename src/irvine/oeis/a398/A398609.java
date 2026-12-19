package irvine.oeis.a398;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A398609 Number of prime-free self-conjugate 2-dimensional vector partitions of (n, n).
 * @author Sean A. Irvine
 */
public class A398609 extends GfSequence {

  /** Construct the sequence. */
  public A398609() {
    super(0, SQ.divide(SQ.oneMinusXToTheN(1), Series.createProduct("(1 - x^k) * (1 - x^(2*k))^k * (1 - x^(2*k-1))^k", 1)));
  }
}
