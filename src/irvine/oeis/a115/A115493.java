package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115493 Number of monic irreducible polynomials of degree 3 in GF(2^n)[x,y].
 * @author Gregory Morse
 */
public class A115493 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115493() {
    super(3, n -> 2, n -> Z.ONE.shiftLeft(n));
  }
}
