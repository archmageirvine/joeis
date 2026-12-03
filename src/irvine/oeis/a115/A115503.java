package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115503 Number of monic irreducible polynomials of degree 4 in GF(2^n)[x1,x2,x3,x4].
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A115503 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115503() {
    super(4, n -> 4, n -> Z.ONE.shiftLeft(n));
  }
}
