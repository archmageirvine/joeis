package irvine.oeis.a214;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A214528 a(n) = least k&gt;0 such that n! divides Fibonacci(k).
 * @author Gregory Morse
 */
public class A214528 extends Sequence0 {

  private final Map<Z, Integer> mExponents = new HashMap<>();
  private long mN = -1;
  private Z mRank = Z.ONE;

  @Override
  public Z next() {
    if (++mN > 1) {
      final FactorSequence fs = Jaguar.factor(mN);
      for (final Z p : fs.toZArray()) {
        final int exponent = mExponents.merge(p, fs.getExponent(p), Math::addExact);
        mRank = mRank.lcm(QuadraticFibonacci.primePowerRank(1, p, exponent));
      }
    }
    return mRank;
  }
}
