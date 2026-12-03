package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115505 Number of monic irreducible polynomials of degree 2 in GF(2^n)[x1,x2,x3,x4,x5].
 * @author Gregory Morse
 */
public class A115505 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115505() {
    super(2, n -> 5, n -> Z.ONE.shiftLeft(n));
  }
}
