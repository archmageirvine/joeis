package irvine.oeis.a353;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A353167 Polynomials over GF(2) that are divisible by (x+1)^2 = x^2+1, encoded as binary numbers.
 * @author Gregory Morse
 */
public class A353167 extends FilterSequence {

  /** Construct the sequence. */
  public A353167() {
    super(1, new A001477(), n -> BinaryPolynomial.divideAndRemainder(n, Z.FIVE)[1].isZero());
  }
}
