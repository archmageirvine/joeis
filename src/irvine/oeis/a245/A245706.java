package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A245706 Permutation of natural numbers: a(n) = A245707(A245608(n)).
 * @author Gregory Morse
 */
public class A245706 extends CachedSequence {

  /** Construct the sequence. */
  public A245706() {
    super(1);
  }

  private final A245707 mOuter = new A245707();
  private final A245608 mInner = new A245608();

  @Override
  protected Z compute(final Z n) {
    return mOuter.a(mInner.a(n));
  }
}
