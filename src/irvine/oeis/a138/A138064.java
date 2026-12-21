package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A138064 A triangular sequence from the Z/nZ matrix addition tables as in sequence A095897 as coefficients of characteristic polynomials: M(n,m)=Mod[n + m, d] for n &lt;=m&lt;=d.
 * @author Gregory Morse
 */
public class A138064 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A138064() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf((i + j - 2) % n);
  }
}
