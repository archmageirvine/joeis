package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115487 Number of monic irreducible polynomials of degree 4 in GF(7)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115487 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115487() {
    super(4, n -> n, n -> Z.valueOf(7));
  }
}
