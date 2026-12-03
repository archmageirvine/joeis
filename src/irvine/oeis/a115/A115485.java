package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115485 Number of monic irreducible polynomials of degree 2 in GF(7)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115485 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115485() {
    super(2, n -> n, n -> Z.valueOf(7));
  }
}
