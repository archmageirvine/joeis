package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.memory.MemorySequence;

/**
 * A098552 A098550(A098550(n)).
 * @author Gregory Morse
 */
public class A098552 extends AbstractSequence {

  /** Construct the sequence. */
  public A098552() {
    super(1);
  }

  private final MemorySequence mA = MemorySequence.cache(1, new A098550());
  private long mN = 0;
  @Override
  public Z next() {
    return mA.a(mA.a(++mN));
  }
}
