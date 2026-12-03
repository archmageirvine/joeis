package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115480 Number of monic irreducible polynomials of degree 5 in GF(3)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115480 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115480() {
    super(5, n -> n, n -> Z.valueOf(3));
  }
}
