package irvine.oeis.a338;

import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A338633 G.f. A(x) satisfies: 1 = A(x) - x/(A(x) - 2^3*x/(A(x) - 3^3*x/(A(x) - 4^3*x/(A(x) - 5^3*x/(A(x) - 6^3*x/(A(x) - ...)))))), a continued fraction relation.
 * @author Gregory Morse
 */
public class A338633 extends A338632 {

  /** Construct the sequence. */
  public A338633() {
    super((k, s) -> SeriesRing.SZ.coerce(Z.valueOf(k).pow(3)));
  }
}
