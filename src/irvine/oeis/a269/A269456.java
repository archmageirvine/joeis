package irvine.oeis.a269;

import irvine.oeis.BinaryPolynomialFactorTriangle;

/**
 * A269456 Triangular array T(n,k) read by rows: T(n,k) is the number of degree n monic polynomials in GF(2)[x] with exactly k factors in its unique factorization into irreducible polynomials.
 * @author Gregory Morse
 */
public class A269456 extends BinaryPolynomialFactorTriangle {

  /** Construct the sequence. */
  public A269456() {
    super(false);
  }
}
