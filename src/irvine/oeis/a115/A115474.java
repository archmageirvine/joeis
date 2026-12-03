package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115474 Number of monic irreducible polynomials of degree 3 in GF(2)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115474 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115474() {
    super(3, n -> n, n -> Z.valueOf(2));
  }
}
