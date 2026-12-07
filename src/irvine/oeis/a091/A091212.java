package irvine.oeis.a091;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A091212 Composite numbers whose binary representation encodes a polynomial reducible over GF(2).
 * @author Gregory Morse
 */
public class A091212 extends FilterSequence {

  /** Construct the sequence. */
  public A091212() {
    super(1, new A000027().skip(3), n -> !Predicates.PRIME.is(n) && !BinaryPolynomial.isIrreducible(n));
  }
}
