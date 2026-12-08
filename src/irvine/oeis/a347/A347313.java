package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;

/**
 * A347313 Index of prime(n) in A347113, or -1 if that prime never appears.
 * @author Gregory Morse
 */
public class A347313 extends AbstractSequence {

  /** Construct the sequence. */
  public A347313() {
    super(1);
  }

  private final Sequence mInverse = new A347306();
  private final Sequence mPrimes = new A000040();
  private Z mIndex = Z.ZERO;
  @Override
  public Z next() {
    final Z p = mPrimes.next();
    Z position;
    do {
      position = mInverse.next();
      mIndex = mIndex.add(1);
    } while (mIndex.compareTo(p) < 0);
    return position;
  }
}
