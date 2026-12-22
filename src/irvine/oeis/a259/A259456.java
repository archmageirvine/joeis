package irvine.oeis.a259;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A259456 Triangle read by rows, giving coefficients in an expansion of absolute values of Stirling numbers of the first kind in terms of binomial coefficients.
 * @author Gregory Morse
 */
public class A259456 extends Triangle {

  /** Construct the sequence. */
  public A259456() {
    setOffset(0);
  }

  @Override
  public Z compute(final int row, final int col) {
    final int n = row + 1;
    final int k = col + 1;
    return ((Z.valueOf(k).compareTo(Z.ONE) < 0) || (Z.valueOf(k)
      .compareTo(Z.valueOf(n)) > 0)) ? Z.ZERO : (Z.valueOf(n).equals(Z.ONE) ? Z.ONE : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact() - 1), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact() - 1)).add(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact() - 1), Math.toIntExact(k - 1))).multiply(Z.valueOf(n).add(k).subtract(1)));
  }
}
