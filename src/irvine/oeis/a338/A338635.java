package irvine.oeis.a338;

import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A338635 G.f. A(x) satisfies: 1 = A(x) - x/(A(x) - 3*x/(A(x) - 6*x/(A(x) - 10*x/(A(x) - 15*x/(A(x) - 21*x/(A(x) - 28*x/(A(x) - ... - (n*(n+1)/2)*x/(A(x) - ...))))))), a continued fraction relation.
 * @author Gregory Morse
 */
public class A338635 extends A338632 {

  /** Construct the sequence. */
  public A338635() {
    super((k, s) -> SeriesRing.SZ.coerce(Z.valueOf(k).multiply(k + 1).divide2()));
  }
}
