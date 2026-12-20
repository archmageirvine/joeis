package irvine.oeis.a393;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A393867 Logarithmic derivative of A393866.
 * @author Gregory Morse
 */
public class A393867 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = Series.create(new A393866());
    return SQ.shift(SQ.divide(SQ.diff(s), s), 1);
  }

  /** Construct the sequence. */
  public A393867() {
    super(1, gf());
  }
}
