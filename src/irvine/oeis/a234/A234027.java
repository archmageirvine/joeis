package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a054.A054429;
import irvine.oeis.a193.A193231;

/**
 * A234027 Self-inverse permutation of nonnegative integers, A054429-conjugate of blue code: a(n) = A054429(A193231(A054429(n))).
 * @author Gregory Morse
 */
public class A234027 extends CachedSequence {

  /** Construct the sequence. */
  public A234027() {
    this(new A054429(), DirectSequence.create(new A193231()));
  }

  private A234027(final DirectSequence conjugator, final DirectSequence action) {
    super(0, n -> n.isZero() ? Z.ZERO : conjugator.a(action.a(conjugator.a(n))));
  }
}
