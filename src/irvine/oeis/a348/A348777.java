package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a347.A347113;
import irvine.oeis.a347.A347313;
import irvine.oeis.memory.MemorySequence;

/**
 * A348777 a(n) = term in A347113 that precedes the n-th prime. Set a(n) = -1 if prime(n) does not appear in A347113.
 * A347113.
 * @author Gregory Morse
 */
public class A348777 extends AbstractSequence {

  /** Construct the sequence. */
  public A348777() {
    super(1);
  }

  private final Sequence mPositions = new A347313();
  private final MemorySequence mA = MemorySequence.cachedSequence(new A347113());
  @Override
  public Z next() {
    return mA.a(mPositions.next().intValueExact() - 2L);
  }
}
