package irvine.oeis.a091;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A091242 Reducible polynomials over GF(2), coded in binary.
 * @author Gregory Morse
 */
public class A091242 extends FilterSequence {

  /** Construct the sequence. */
  public A091242() {
    super(1, new A000027().skip(3), n -> !BinaryPolynomial.isIrreducible(n));
  }
}
