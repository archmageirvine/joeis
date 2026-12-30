package irvine.oeis.a338;

import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A338634 G.f. A(x) satisfies: 1 = A(x) - x/(A(x) - 2^4*x/(A(x) - 3^4*x/(A(x) - 4^4*x/(A(x) - 5^4*x/(A(x) - 6^4*x/(A(x) - ... )))))), a continued fraction relation.
 * @author Gregory Morse
 */
public class A338634 extends A338632 {

  /** Construct the sequence. */
  public A338634() {
    super((k, s) -> SeriesRing.SZ.coerce(Z.valueOf(k).pow(4)));
  }
}
