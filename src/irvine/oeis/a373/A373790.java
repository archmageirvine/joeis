package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a372.A372073;
import irvine.oeis.memory.MemorySequence;

/**
 * A373790 The term that immediately precedes prime(n) in A373390.
 * @author Gregory Morse
 */
public class A373790 extends AbstractSequence {

  /** Construct the sequence. */
  public A373790() {
    super(1);
  }

  private final MemorySequence mA = MemorySequence.cache(1, new A373390());
  private final Sequence mPositions = new A372073();
  @Override
  public Z next() {
    return mA.a(mPositions.next().subtract(1));
  }
}
