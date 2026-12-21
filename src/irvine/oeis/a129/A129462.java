package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A129462 Coefficients of the v=2 member of a family of certain orthogonal polynomials.
 * @author Gregory Morse
 */
public class A129462 extends Triangle {

  /** Construct the sequence. */
  public A129462() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return ((Z.valueOf(k).compareTo(Z.ZERO) < 0) || (Z.valueOf(k)
      .compareTo(Z.valueOf(n)) > 0)) ? Z.ZERO : (Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Z.valueOf(n)
      .subtract(1).multiply(2).multiply(Z.valueOf(n).subtract(2)).subtract(1)
      .multiply(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k)))
      .subtract(Z.valueOf(n).subtract(1).multiply(Z.valueOf(n).subtract(3)).pow(2)
      .multiply(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(k))))
      .add(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k)
      .subtract(1).longValueExact()))));
  }
}
