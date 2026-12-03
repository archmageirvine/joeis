package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.MonicIrreduciblePolynomialSequence;

/**
 * A115481 Number of monic irreducible polynomials of degree 2 in GF(5)[x1,...,xn].
 * @author Gregory Morse
 */
public class A115481 extends MonicIrreduciblePolynomialSequence {

  /** Construct the sequence. */
  public A115481() {
    super(2, n -> n, n -> Z.valueOf(5));
  }
}
