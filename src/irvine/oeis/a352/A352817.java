package irvine.oeis.a352;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A352817 G.f. A(x) satisfies: 1 - x = Sum_{n&gt;=0} x^n * (x^(2*n) + (-1)^n*A(x))^n.
 * @author Gregory Morse
 */
public class A352817 extends ImplicitSeriesSum {

  protected A352817(final int offset, final int power) {
    // When the constant term vanishes, solve for A(x)/x instead.
    super(1, false, Q::new, (k, a) -> {
      final long j = k + 1;
      final long d = j * power - offset;
      final Series<Q> term = SQ.pow(SQ.add(SQ.monomial(d), (j & 1) == 0 ? a : SQ.negate(a)), j);
      return k == power - offset ? SQ.add(SQ.one(), term) : term;
    });
    setOffset(offset);
  }

  /** Construct the sequence. */
  public A352817() {
    this(0, 2);
  }
}
