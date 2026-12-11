package irvine.oeis.a280;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057889;

/**
 * A280505 The palindromic kernel of n in base 2 (with carryless GF(2)[X] factorization): a(n) = A091255(n,A057889(n)).
 * @author Gregory Morse
 */
public class A280505 extends CachedSequence {

  /** Construct the sequence. */
  public A280505() {
    this(DirectSequence.create(new A057889()));
  }

  private A280505(final DirectSequence source) {
    super(1, n -> BinaryPolynomial.gcd(n, source.a(n)));
  }
}
