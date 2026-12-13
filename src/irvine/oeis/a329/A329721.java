package irvine.oeis.a329;

import irvine.oeis.BinaryPolynomialFactorTriangle;

/**
 * A329721 Irregular triangular array T(n,k) read by rows: T(n,k) is the number of degree n monic polynomials in GF(2)[x] with exactly k distinct factors in its unique factorization into irreducible polynomials.
 * @author Gregory Morse
 */
public class A329721 extends BinaryPolynomialFactorTriangle {

  /** Construct the sequence. */
  public A329721() {
    super(true);
  }
}
