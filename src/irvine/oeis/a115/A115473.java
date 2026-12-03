package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115473 Number of monic irreducible polynomials of degree 2 in GF(2)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115473 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115473() {
    super(2, n -> n, n -> Z.valueOf(2));
  }
}
