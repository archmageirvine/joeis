package irvine.oeis.a338;

import irvine.math.series.SeriesRing;

/**
 * A338747 G.f. A(x) satisfies: 1 = A(x) - x/(A(x) - x*A(x)/(A(x) - x*A(x)^2/(A(x) - x*A(x)^3/(A(x) - x*A(x)^4/(A(x) ...))))), a continued fraction relation.
 * @author Gregory Morse
 */
public class A338747 extends A338632 {

  /** Construct the sequence. */
  public A338747() {
    super((k, s) -> SeriesRing.SZ.pow(s, k - 1));
  }
}
