package irvine.oeis.a284;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a005.A005802;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A284712 Number of indecomposable permutations avoiding the pattern 4321.
 * @author Gregory Morse
 */
public class A284712 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> total = Series.create(new A005802());
    return SQ.subtract(SQ.one(), SQ.divide(SQ.one(), total));
  }

  /** Construct the sequence. */
  public A284712() {
    super(1, gf());
  }
}
