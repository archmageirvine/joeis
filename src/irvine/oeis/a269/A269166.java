package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A269166 If A269162(n) = 0, then a(n) = 0, otherwise a(n) = 1 + a(A269162(n)).
 * @author Gregory Morse
 */
public class A269166 extends CachedSequence {

  private final A269162 mPredecessor = new A269162();

  /** Construct the sequence. */
  public A269166() {
    super(0);
  }

  @Override
  protected Z compute(final Z n) {
    final Z k = mPredecessor.a(n);
    return k.isZero() ? Z.ZERO : a(k).add(1);
  }
}
