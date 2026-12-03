package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115502 Number of monic irreducible polynomials of degree 3 in GF(2^n)[x1,x2,x3,x4].
 * @author Gregory Morse
 */
public class A115502 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115502() {
    super(3, n -> 4, n -> Z.ONE.shiftLeft(n));
  }
}
