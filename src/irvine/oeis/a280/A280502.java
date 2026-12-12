package irvine.oeis.a280;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A280502 a(n) = A280500(n, A280501(n)).
 * @author Gregory Morse
 */
public class A280502 extends PairTransformSequence {

  /** Construct the sequence. */
  public A280502() {
    super(1, new A000027(), new A280501(), (k, n, g) -> BinaryPolynomial.divideAndRemainder(n, g)[0]);
  }
}
