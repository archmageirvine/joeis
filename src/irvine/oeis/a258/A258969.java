package irvine.oeis.a258;

import irvine.math.q.Q;
import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A258969 E.g.f.: A'(x) = 1 + A(x)^3, with A(0)=1.
 * @author Gregory Morse
 */
public class A258969 extends EgfSequence {

  private static Series<Q> solution(final int power) {
    final ProxySeries<Q> a = new ProxySeries<>();
    return a.set(SQ.integrate(SQ.add(SQ.one(), SQ.powUnsafe(a, power)), Q.ONE));
  }

  /**
   * Construct the series.
   * @param power exponent in the differential equation
   */
  protected A258969(final int power) {
    super(0, solution(power));
  }

  /** Construct the sequence. */
  public A258969() {
    this(3);
  }
}
