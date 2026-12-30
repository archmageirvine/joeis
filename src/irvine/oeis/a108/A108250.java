package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A108250 Primes p such that p + googol is prime.
 * @author Gregory Morse
 */
public class A108250 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final Z mCenter;
  private final boolean mBelow;

  /** Construct the sequence. */
  public A108250() {
    this(Z.TEN.pow(100), false);
  }

  /**
   * Prime distances to primes on one side of a fixed integer.
   * @param center reference integer
   * @param below search below the reference integer
   */
  protected A108250(final Z center, final boolean below) {
    mCenter = center;
    mBelow = below;
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrimes.next();
      final Z q = mBelow ? mCenter.subtract(p) : mCenter.add(p);
      if (q.compareTo(Z.TWO) < 0) {
        return null;
      }
      if (q.bigIntegerValue().isProbablePrime(100)) {
        return p;
      }
    }
  }
}
