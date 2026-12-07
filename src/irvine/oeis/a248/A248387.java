package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a090.A090252;
import irvine.oeis.a247.A247665;

/**
 * A248387 a(n) = index of n-th prime in A247665.
 * @author Gregory Morse
 */
public class A248387 extends AbstractSequence {

  /** Construct the sequence. */
  public A248387() {
    super(1);
  }

  private final A090252 mA = new A247665();
  private long mIndex = 0;
  @Override
  public Z next() {
    do {
      ++mIndex;
      mA.next();
    } while (!mA.isPrimeTerm());
    return Z.valueOf(mIndex);
  }
}
