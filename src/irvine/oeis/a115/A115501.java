package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115501 Number of monic irreducible polynomials of degree 2 in GF(2^n)[x1,x2,x3,x4].
 * @author Gregory Morse
 */
public class A115501 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115501() {
    super(2, n -> 4, n -> Z.ONE.shiftLeft(n));
  }
}
