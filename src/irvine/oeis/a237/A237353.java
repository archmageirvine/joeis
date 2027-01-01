package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a001.A001221;
import irvine.oeis.memory.MemorySequence;

/**
 * A237353 For n=g+h, a(n) is the minimum value of omega(g)+omega(h).
 * @author Gregory Morse
 */
public class A237353 extends AbstractSequence {

  private final MemorySequence mOmega = MemorySequence.cache(1, new A001221());
  private long mN = 1;

  /** Construct the sequence. */
  public A237353() {
    super(2);
  }

  @Override
  public Z next() {
    ++mN;
    Z best = mOmega.a(mN - 1);
    for (long k = 2; k <= mN / 2 && best.compareTo(Z.TWO) > 0; ++k) {
      best = best.min(mOmega.a(k).add(mOmega.a(mN - k)));
    }
    return best;
  }
}
