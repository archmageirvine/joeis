package irvine.oeis.a030;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A030017 a(1) = 1, a(n+1) = Sum_{k = 1..n} p(k)*a(n+1-k), where p(k) is the k-th prime.
 * @author Sean A. Irvine
 */
public class A030017 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A030017() {
    super(1, SQ.divide(SQ.x(), SQ.subtract(SQ.one(), SQ.shift(Series.create((Sequence) new A000040()), 1))));
  }
}
