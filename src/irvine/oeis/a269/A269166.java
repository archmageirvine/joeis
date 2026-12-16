package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * A269166 If A269162(n) = 0, then a(n) = 0, otherwise a(n) = 1 + a(A269162(n)).
 * @author Gregory Morse
 */
public class A269166 extends MemorySequence {

  private final Sequence mPredecessor = new A269162();

  @Override
  protected Z computeNext() {
    final Z k = mPredecessor.next();
    return k.isZero() ? Z.ZERO : a(k).add(1);
  }
}
