package irvine.oeis.a091;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A091250 List of primitive irreducible polynomials over GF(2), interpreted as binary vectors, then written in base 10.
 * 10.
 * @author Gregory Morse
 */
public class A091250 extends FilterSequence {

  /** Construct the sequence. */
  public A091250() {
    super(1, new A000027().skip(2), BinaryPolynomial::isPrimitive);
  }
}
