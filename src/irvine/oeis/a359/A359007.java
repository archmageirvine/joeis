package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a181.A181391;
import irvine.oeis.memory.MemorySequence;

/**
 * A359007 a(n) = b(n-b(n)) where b is Van Eck's sequence A181391.
 * @author Gregory Morse
 */
public class A359007 extends AbstractSequence {

  /** Construct the sequence. */
  public A359007() {
    super(1);
  }

  private final MemorySequence mA = MemorySequence.cache(1, new A181391());
  private long mN;
  @Override
  public Z next() {
    final Z term = mA.a(++mN);
    return mA.a(mN - term.longValueExact());
  }
}
