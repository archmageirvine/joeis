package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115475 Number of monic irreducible polynomials of degree 4 in GF(2)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115475 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115475() {
    super(4, n -> n, n -> Z.valueOf(2));
  }
}
