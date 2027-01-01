package irvine.oeis.a107;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A107945 G.f. A(x) satisfies: A(x) = x*f(A(x),A(x)^2/x) where f(,) is Ramanujan's theta function; i.e., A(x) = x*Sum_{n=-oo,+oo} A(x)^(n*(n+1)/2) * (A(x)^2/x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A107945 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A107945() {
    super(1, false, k -> new Q(k).square(), (k, a) -> {
        final long e = 3 * k * k;
        return SQ.add(SQ.pow(a, (e - k) / 2), SQ.pow(a, (e + k) / 2));
      });
    setOffset(1);
  }
}
