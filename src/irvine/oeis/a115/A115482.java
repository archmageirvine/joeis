package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115482 Number of monic irreducible polynomials of degree 3 in GF(5)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115482 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115482() {
    super(3, n -> n, n -> Z.valueOf(5));
  }
}
