package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115488 Number of monic irreducible polynomials of degree 5 in GF(7)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115488 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115488() {
    super(5, n -> n, n -> Z.valueOf(7));
  }
}
