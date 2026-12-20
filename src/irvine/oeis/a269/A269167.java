package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.Sequence;

/**
 * A269167 Permutation of natural numbers: a(1) = 1, a(A269160(n)) = 2*a(n), a(A269164(n+1)) = 1+(2*a(n)).
 * @author Gregory Morse
 */
public class A269167 extends CachedSequence {

  private final Sequence mPredecessor = new A269162().skip(2);
  private int mRank = 0;

  /** Construct the sequence. */
  public A269167() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    // Update the prefix state in order even when terms are requested out of order.
    while (values().size() < n - 1) {
      a(values().size() + 1);
    }
    if (n == 1) {
      return Z.ONE;
    }
    final Z k = mPredecessor.next();
    return k.isZero() ? a(++mRank).multiply2().add(1) : a(k).multiply2();
  }
}
