package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115479 Number of monic irreducible polynomials of degree 4 in GF(3)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115479 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115479() {
    super(4, n -> n, n -> Z.valueOf(3));
  }
}
