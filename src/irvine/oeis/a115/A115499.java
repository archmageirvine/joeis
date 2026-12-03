package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115499 Number of monic irreducible polynomials of degree 5 in GF(2^n)[x,y,z].
 * @author Gregory Morse
 */
public class A115499 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115499() {
    super(5, n -> 3, n -> Z.ONE.shiftLeft(n));
  }
}
