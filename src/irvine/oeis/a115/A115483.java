package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115483 Number of monic irreducible polynomials of degree 4 in GF(5)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115483 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115483() {
    super(4, n -> n, n -> Z.valueOf(5));
  }
}
