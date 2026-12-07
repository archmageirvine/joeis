package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a098.A098550;
import irvine.oeis.memory.MemorySequence;

/**
 * A253766 Bisection of A098550.
 * @author Gregory Morse
 */
public class A253766 extends AbstractSequence {

  /** Construct the sequence. */
  public A253766() {
    super(1);
  }

  private final MemorySequence mA = MemorySequence.cache(1, new A098550());
  private long mN = 0;
  @Override
  public Z next() {
    mN += 2;
    return mA.a(mN);
  }
}
