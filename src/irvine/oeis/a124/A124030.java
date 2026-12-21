package irvine.oeis.a124;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A124030 Binomial centered tridiagonal matrices as a triangular sequence: t(n,m.d)=If[n + m - 1 == d, binomial[d - 1, n - 1], If[n + m == d, -1, If[n + m - 2 == d, -1, 0]]].
 * @author Gregory Morse
 */
public class A124030 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A124030() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    // The published terms use the main diagonal, not the antidiagonal of the displayed formula.
    return i == j ? Binomial.binomial(n - 1, i - 1) : Math.abs(i - j) == 1 ? Z.NEG_ONE : Z.ZERO;
  }
}
