package irvine.oeis.a091;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a014.A014580;

/**
 * A091249 A014580-indices of primitive irreducible GF(2)[X]-polynomials.
 * @author Gregory Morse
 */
public class A091249 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A091249() {
    super(1, 1, new A014580(), BinaryPolynomial::isPrimitive);
  }
}
