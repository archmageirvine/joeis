package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115495 Number of monic irreducible polynomials of degree 5 in GF(2^n)[x,y].
 * @author Gregory Morse
 */
public class A115495 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115495() {
    super(5, n -> 2, n -> Z.ONE.shiftLeft(n));
  }
}
