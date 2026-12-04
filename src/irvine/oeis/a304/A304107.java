package irvine.oeis.a304;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A304107 Analog for squarefree numbers when n is factored in polynomial ring GF(2)[X], so that the binary expansion of n defines the corresponding (0,1)-polynomial. These are numbers n such that the said polynomial doesn't have any duplicated irreducible divisors.
 * expansion of n defines the corresponding (0,1)-polynomial. These are numbers n such that the said polynomial
 * doesn't have any duplicated irreducible divisors.
 * @author Gregory Morse
 */
public class A304107 extends FilterSequence {

  /** Construct the sequence. */
  public A304107() {
    super(1, new A000027(), BinaryPolynomial::isSquareFree);
  }
}
