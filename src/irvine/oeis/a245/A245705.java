package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A245705 Permutation of natural numbers: a(n) = A245607(A245708(n)).
 * @author Gregory Morse
 */
public class A245705 extends CachedSequence {

  /** Construct the sequence. */
  public A245705() {
    super(1);
  }

  private final A245607 mOuter = new A245607();
  private final A245708 mInner = new A245708();

  @Override
  protected Z compute(final Z n) {
    return mOuter.a(mInner.a(n));
  }
}
