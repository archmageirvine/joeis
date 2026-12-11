package irvine.oeis.a280;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A280504 a(n) = A280500(n,A280503(n)).
 * @author Gregory Morse
 */
public class A280504 extends PairTransformSequence {

  /** Construct the sequence. */
  public A280504() {
    super(1, new A000027(), new A280503(), (k, n, g) -> BinaryPolynomial.divideAndRemainder(n, g)[0]);
  }
}
