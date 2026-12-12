package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a059.A059893;
import irvine.oeis.a193.A193231;

/**
 * A234024 Self-inverse permutation of nonnegative integers, A059893-conjugate of blue code: a(n) = A059893(A193231(A059893(n))).
 * @author Gregory Morse
 */
public class A234024 extends CachedSequence {

  /** Construct the sequence. */
  public A234024() {
    this(new A059893(), DirectSequence.create(new A193231()));
  }

  private A234024(final DirectSequence conjugator, final DirectSequence action) {
    super(0, n -> n.isZero() ? Z.ZERO : conjugator.a(action.a(conjugator.a(n))));
  }
}
