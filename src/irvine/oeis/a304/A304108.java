package irvine.oeis.a304;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A304108 Numbers n such that the (0,1)-polynomial encoded in binary expansion of n has at least one duplicated irreducible divisor when the factorization is done in polynomial ring GF(2)[X].
 * irreducible divisor when the factorization is done in polynomial ring GF(2)[X].
 * @author Gregory Morse
 */
public class A304108 extends FilterSequence {

  /** Construct the sequence. */
  public A304108() {
    super(1, new A000027(), n -> !BinaryPolynomial.isSquareFree(n));
  }
}
