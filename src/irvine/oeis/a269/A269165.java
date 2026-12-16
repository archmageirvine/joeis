package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * A269165 If A269162(n) = 0, then a(n) = n, otherwise a(n) = a(A269162(n)).
 * @author Gregory Morse
 */
public class A269165 extends MemorySequence {

  private final Sequence mPredecessor = new A269162();

  @Override
  protected Z computeNext() {
    final Z k = mPredecessor.next();
    return k.isZero() ? Z.valueOf(size()) : a(k);
  }
}
