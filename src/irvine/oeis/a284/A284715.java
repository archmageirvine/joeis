package irvine.oeis.a284;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a000.A000108;
import irvine.oeis.a005.A005802;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A284715 Number of indecomposable permutations avoiding the pattern 3214.
 * @author Gregory Morse
 */
public class A284715 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> total = Series.create(new A005802());
    final Series<Q> catalan = Series.create(new A000108());
    return SQ.divide(SQ.subtract(total, SQ.one()), catalan);
  }

  /** Construct the sequence. */
  public A284715() {
    super(1, gf());
  }
}
