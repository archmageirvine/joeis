package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115497 Number of monic irreducible polynomials of degree 3 in GF(2^n)[x,y,z].
 * @author Gregory Morse
 */
public class A115497 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115497() {
    super(3, n -> 3, n -> Z.ONE.shiftLeft(n));
  }
}
