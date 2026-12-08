package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a354.A354169;
import irvine.oeis.memory.MemorySequence;

/**
 * A355701 a(n) = Product of prime(k+1) where k runs through the exponents of the positions 2^k of the 1-bits in A354169(n).
 * A354169(n).
 * @author Gregory Morse
 */
public class A355701 extends AbstractSequence {

  /** Construct the sequence. */
  public A355701() {
    super(0);
  }

  private final A354169 mA = new A354169();
  private final MemorySequence mPrimes = MemorySequence.cachedSequence(new A000040());
  @Override
  public Z next() {
    mA.advance();
    final int low = mA.lowBit();
    final int high = mA.highBit();
    if (low < 0) {
      return Z.ONE;
    }
    return low == high ? mPrimes.a(low) : mPrimes.a(low).multiply(mPrimes.a(high));
  }
}
