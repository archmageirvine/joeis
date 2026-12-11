package irvine.oeis.a280;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a193.A193231;

/**
 * A280501 "Blue kernel" of n: a(n) = A091255(n, A193231(n)).
 * @author Gregory Morse
 */
public class A280501 extends CachedSequence {

  /** Construct the sequence. */
  public A280501() {
    this(DirectSequence.create(new A193231()));
  }

  private A280501(final DirectSequence source) {
    super(1, n -> BinaryPolynomial.gcd(n, source.a(n)));
  }
}
