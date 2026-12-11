package irvine.oeis.a280;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056539;

/**
 * A280503 a(n) = A091255(n,A056539(n)).
 * @author Gregory Morse
 */
public class A280503 extends CachedSequence {

  /** Construct the sequence. */
  public A280503() {
    this(DirectSequence.create(new A056539()));
  }

  private A280503(final DirectSequence source) {
    super(1, n -> BinaryPolynomial.gcd(n, source.a(n)));
  }
}
