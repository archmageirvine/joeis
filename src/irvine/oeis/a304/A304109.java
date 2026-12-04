package irvine.oeis.a304;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304109 a(n) = 1 if binary expansion of n encodes a squarefree (0,1)-polynomial when the factorization is done in polynomial ring GF(2)[X], 0 otherwise.
 * polynomial ring GF(2)[X], 0 otherwise.
 * @author Gregory Morse
 */
public class A304109 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304109() {
    super(1, new A000027(), n -> BinaryPolynomial.isSquareFree(n) ? Z.ONE : Z.ZERO);
  }
}
