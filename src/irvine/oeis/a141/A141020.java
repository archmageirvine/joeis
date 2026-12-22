package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A141020 Pascal-like triangle with index of asymmetry y = 4 and index of obliqueness z = 0.
 * @author Gregory Morse
 */
public class A141020 extends Triangle {

  /** Construct the sequence. */
  public A141020() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return ((Z.valueOf(k).compareTo(Z.ZERO) < 0) || (Z.valueOf(k)
      .compareTo(Z.valueOf(n)) > 0)) ? Z.ZERO : ((Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : (Z.valueOf(k).equals(Z.valueOf(n).subtract(1)) ? Z.TWO : (Z.valueOf(k).equals(Z.valueOf(n).subtract(2)) ? Z.FOUR : (Z.valueOf(k).equals(Z.valueOf(n).subtract(3)) ? Z.EIGHT : (Z.valueOf(k).equals(Z.valueOf(n).subtract(4)) ? Z.valueOf(16) : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k)).add(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(k))).add(get(Math.toIntExact(Z.valueOf(n).subtract(3).longValueExact()), Math.toIntExact(k))).add(get(Math.toIntExact(Z.valueOf(n).subtract(4).longValueExact()), Math.toIntExact(k))).add(get(Math.toIntExact(Z.valueOf(n).subtract(5).longValueExact()), Math.toIntExact(k))).add(get(Math.toIntExact(Z.valueOf(n).subtract(5).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))))))));
  }
}
