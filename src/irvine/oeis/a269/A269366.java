package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * A269366 a(1) = 1, a(2n) = A269361(1+a(n)), a(2n+1) = A269363(a(n)).
 * @author Gregory Morse
 */
public class A269366 extends CachedSequence {

  private final DirectSequence mEven = DirectSequence.create(new A269361());
  private final DirectSequence mOdd = DirectSequence.create(new A269363());

  /** Construct the sequence. */
  public A269366() {
    super(1);
  }

  @Override
  protected Z compute(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final Z previous = a(n.divide2());
    return n.isEven() ? mEven.a(previous.add(1)) : mOdd.a(previous);
  }
}
