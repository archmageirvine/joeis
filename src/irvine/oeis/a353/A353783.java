package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A353783 a(n) = LCM_{p^e||n} sigma(p^e), where n = Product_{p^e||n}, with each p^e the maximal power of prime p that divides n.
 * @author Gregory Morse
 */
public class A353783 extends CachedSequence {
  private final Fast mPrime = new Fast();
  private final boolean mShift;

  /** Construct the sequence. */
  public A353783() {
    this(false);
  }

  /**
   * Construct the LCM transform with optional prime shift.
   * @param shift whether to replace each prime by the next prime
   */
  protected A353783(final boolean shift) {
    super(1);
    mShift = shift;
  }

  @Override
  protected Z compute(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z lcm = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final Z q = mShift ? mPrime.nextPrime(p) : p;
      lcm = lcm.lcm(q.pow(fs.getExponent(p) + 1L).subtract(1).divide(q.subtract(1)));
    }
    return lcm;
  }
}
