package irvine.oeis.a338;

import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A338636 G.f. A(x) satisfies: 1 = A(x) - x/(A(x) - 3^2*x/(A(x) - 5^2*x/(A(x) - 7^2*x/(A(x) - 9^2*x/(A(x) - ...))))), a continued fraction relation.
 * @author Gregory Morse
 */
public class A338636 extends A338632 {

  /** Construct the sequence. */
  public A338636() {
    super((k, s) -> SeriesRing.SZ.coerce(Z.valueOf(2 * k - 1).square()));
  }
}
