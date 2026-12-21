package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A122160 Identity matrices minus Steinbach matrices as characteristic polynomials to give a triangular array I[n]-An[i,j]-&gt; P[k,x] P[k,n]-&gt;T[n,m).
 * @author Gregory Morse
 */
public class A122160 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A122160() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf((i == j ? 1 : 0) - (i + j <= n + 1 ? 1 : 0));
  }
}
