package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a381.A381019;
import irvine.oeis.memory.MemorySequence;

/**
 * A382711 Regarding A381019 as a permutation of the natural numbers, this is the cycle with smallest term 8, read in the forward direction.
 * in the forward direction.
 * @author Gregory Morse
 */
public class A382711 extends AbstractSequence {

  /** Construct the sequence. */
  public A382711() {
    super(1);
  }

  private final MemorySequence mA = MemorySequence.cache(1, new A381019());
  private Z mK;
  @Override
  public Z next() {
    mK = mK == null ? Z.EIGHT : mA.a(mK);
    return mK;
  }
}
