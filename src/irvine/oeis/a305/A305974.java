package irvine.oeis.a305;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A305974 If n is a prime power of the form p^k, k &gt;= 1, then a(n) = -k, otherwise a(n) is the position of n in A361102, numbers that are not prime powers.
 * @author Gregory Morse
 */
public class A305974 extends Sequence1 {

  private final boolean mBase;
  private long mN = 0;
  private long mOther = 0;

  /**
   * Select the prime power label.
   * @param base use the prime rather than its exponent
   */
  protected A305974(final boolean base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A305974() {
    this(false);
  }

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    final Z[] primes = fs.toZArray();
    if (primes.length == 1) {
      return mBase ? primes[0].negate() : Z.valueOf(-fs.getExponent(primes[0]));
    }
    return Z.valueOf(++mOther);
  }
}
