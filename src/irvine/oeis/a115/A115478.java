package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115478 Number of monic irreducible polynomials of degree 3 in GF(3)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115478 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115478() {
    super(3, n -> n, n -> Z.valueOf(3));
  }
}
