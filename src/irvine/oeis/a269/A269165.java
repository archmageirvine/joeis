package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A269165 If A269162(n) = 0, then a(n) = n, otherwise a(n) = a(A269162(n)).
 * @author Gregory Morse
 */
public class A269165 extends CachedSequence {

  private final A269162 mPredecessor = new A269162();

  /** Construct the sequence. */
  public A269165() {
    super(0);
  }

  @Override
  protected Z compute(final Z n) {
    final Z k = mPredecessor.a(n);
    return k.isZero() ? n : a(k);
  }
}
