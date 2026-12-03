package irvine.oeis.a091;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A091252 Nonprimitive irreducible polynomials over GF(2).
 * @author Gregory Morse
 */
public class A091252 extends FilterSequence {

  /** Construct the sequence. */
  public A091252() {
    super(1, new A000027().skip(1), n -> BinaryPolynomial.isIrreducible(n) && !BinaryPolynomial.isPrimitive(n));
  }
}
