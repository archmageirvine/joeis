package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000041;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A054440 Number of ordered pairs of partitions of n with no common parts.
 * @author Sean A. Irvine
 */
public class A054440 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A054440() {
    super(0, new LambdaSequence(0, n -> Functions.PARTITIONS.z(n).square()), new A000041());
  }
}
