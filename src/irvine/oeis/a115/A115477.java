package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115477 Number of monic irreducible polynomials of degree 2 in GF(3)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115477 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115477() {
    super(2, n -> n, n -> Z.valueOf(3));
  }
}
