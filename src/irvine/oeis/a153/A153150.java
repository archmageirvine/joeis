package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056539;
import irvine.oeis.a059.A059893;

/**
 * A153150 Self-inverse permutation of natural numbers: A059893-conjugate of A056539.
 * @author Gregory Morse
 */
public class A153150 extends CachedSequence {

  /** Construct the sequence. */
  public A153150() {
    this(new A059893(), DirectSequence.create(new A056539()));
  }

  private A153150(final DirectSequence conjugator, final DirectSequence action) {
    super(0, n -> n.isZero() ? Z.ZERO : conjugator.a(action.a(conjugator.a(n))));
  }
}
