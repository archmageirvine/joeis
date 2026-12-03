package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115498 Number of monic irreducible polynomials of degree 4 in GF(2^n)[x,y,z].
 * @author Gregory Morse
 */
public class A115498 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115498() {
    super(4, n -> 3, n -> Z.ONE.shiftLeft(n));
  }
}
