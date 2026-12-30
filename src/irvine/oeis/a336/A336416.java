package irvine.oeis.a336;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A336416 Number of perfect-power divisors of n!.
 * @author Gregory Morse
 */
public class A336416 extends Sequence0 {

  private final boolean mSuperprimorial;
  private final FactorSequence mFactorial = new FactorSequence();
  private final Map<Integer, Z> mPowers = new HashMap<>();
  private Z mTotal = Z.ONE;
  private int mN = -1;

  /** Construct the sequence. */
  public A336416() {
    this(false);
  }

  /**
   * Construct the sequence.
   * @param superprimorial use the superprimorial instead of the factorial
   */
  protected A336416(final boolean superprimorial) {
    mSuperprimorial = superprimorial;
  }

  // Increasing one exponent to e changes the number of d-th powers
  // only for d dividing e, by a factor of (e/d + 1)/(e/d).
  private void increase(final int e) {
    for (final Z divisor : Jaguar.factor(e).divisors()) {
      final int d = divisor.intValueExact();
      if (d > 1) {
        final int mu = Functions.MOBIUS.i(d);
        if (mu != 0) {
          final Z old = mPowers.getOrDefault(d, Z.ONE);
          final Z delta = old.divide(e / d);
          mPowers.put(d, old.add(delta));
          mTotal = mTotal.signedAdd(mu < 0, delta);
        }
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    if (mSuperprimorial) {
      for (int e = 2; e <= mN; ++e) {
        increase(e);
      }
    } else if (mN > 1) {
      final FactorSequence fs = Jaguar.factor(mN);
      for (final Z p : fs.toZArray()) {
        final int old = mFactorial.getExponent(p);
        for (int j = 1; j <= fs.getExponent(p); ++j) {
          increase(old + j);
        }
      }
      mFactorial.merge(fs);
    }
    return mTotal;
  }
}
