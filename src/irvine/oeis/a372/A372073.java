package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.memory.MemorySequence;

/**
 * A372073 Where prime(n) appears in A373390, or -1 if that prime never appears.
 * @author Gregory Morse
 */
public class A372073 extends AbstractSequence {

  /** Construct the sequence. */
  public A372073() {
    super(1);
  }

  private final MemorySequence mInverse = MemorySequence.cache(1, new A372072());
  private final Sequence mPrimes = new A000040();
  @Override
  public Z next() {
    return mInverse.a(mPrimes.next());
  }
}
