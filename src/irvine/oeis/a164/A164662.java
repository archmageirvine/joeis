package irvine.oeis.a164;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A164662 Row sums of triangle A164658 (numerators of coefficients from Integral_{x} T(n,x), with T(n,x) Chebyshev polynomials of the first kind).
 * @author Gregory Morse
 */
public class A164662 extends RowSumSequence {

  /** Construct the sequence. */
  public A164662() {
    super(0, new A164658());
  }
}
