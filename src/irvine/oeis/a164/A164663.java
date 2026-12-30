package irvine.oeis.a164;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A164663 Row sums of triangle A164659 (denominators of coefficients from int(T(n,x),x), with T(n,x) Chebyshev polynomials of the first kind).
 * @author Gregory Morse
 */
public class A164663 extends RowSumSequence {

  /** Construct the sequence. */
  public A164663() {
    super(0, new A164659());
  }
}
