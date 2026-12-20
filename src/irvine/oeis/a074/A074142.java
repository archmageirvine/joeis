package irvine.oeis.a074;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a005.A005097;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A074142 a(n) is the coefficient of x^n in x/(1 + Sum_{k&gt;=1} (1/2)*(prime(k+1) - 1)*x^k).
 * @author Sean A. Irvine
 */
public class A074142 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A074142() {
    super(1, SQ.divide(SQ.x(), SQ.add(SQ.one(), SQ.shift(Series.create((Sequence) new A005097()), 1))));
  }
}
