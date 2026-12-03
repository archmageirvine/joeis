package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115496 Number of monic irreducible polynomials of degree 2 in GF(2^n)[x,y,z].
 * @author Gregory Morse
 */
public class A115496 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115496() {
    super(2, n -> 3, n -> Z.ONE.shiftLeft(n));
  }
}
