package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115494 Number of monic irreducible polynomials of degree 4 in GF(2^n)[x,y].
 * @author Gregory Morse
 */
public class A115494 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115494() {
    super(4, n -> 2, n -> Z.ONE.shiftLeft(n));
  }
}
