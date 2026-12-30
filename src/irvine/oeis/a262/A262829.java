package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A262829 (3,2)-primes (defined in Comments).
 * @author Gregory Morse
 */
public class A262829 extends Sequence1 {

  private final int mSource;
  private final int mTarget;
  private final boolean mBoth;
  private A000040 mPrimes;

  /** Construct the sequence. */
  public A262829() {
    this(3, 2, false);
  }

  /**
   * Construct the sequence.
   * @param source base in which to expand the prime
   * @param target point at which to evaluate its digit polynomial
   * @param both also require the reverse conversion to yield a prime
   */
  protected A262829(final int source, final int target, final boolean both) {
    mSource = source;
    mTarget = target;
    mBoth = both;
  }

  @Override
  public Z next() {
    if (mPrimes == null) {
      mPrimes = new A000040();
    }
    while (true) {
      final Z p = mPrimes.next();
      // Digits at least as large as the target are still valid coefficients.
      if (ZUtils.iterate(p, mSource, Z.ZERO, (s, d, e) -> s.add(Z.valueOf(mTarget).pow(e).multiply(d))).isProbablePrime()
        && (!mBoth || new Z(p.toString(mTarget), mSource).isProbablePrime())) {
        return p;
      }
    }
  }
}
