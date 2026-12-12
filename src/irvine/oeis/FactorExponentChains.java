package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts strict divisor chains of factorials and superprimorials.
 * @author Gregory Morse
 */
public class FactorExponentChains extends Sequence0 {

  private final boolean mFactorial;
  private final boolean mEndAtOne;
  private final Fast mPrime = new Fast();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param factorial true for n!, false for the superprimorial
   * @param endAtOne whether the chain must end at one
   */
  protected FactorExponentChains(final boolean factorial, final boolean endAtOne) {
    mFactorial = factorial;
    mEndAtOne = endAtOne;
  }

  private int[] exponents() {
    if (!mFactorial) {
      final int[] e = new int[mN];
      for (int k = 0; k < e.length; ++k) {
        e[k] = k + 1;
      }
      return e;
    }
    final List<Integer> e = new ArrayList<>();
    for (long p = 2; p <= mN; p = mPrime.nextPrime(p)) {
      int v = 0;
      for (long k = mN / p; k > 0; k /= p) {
        v += (int) k;
      }
      e.add(v);
    }
    return e.stream().mapToInt(Integer::intValue).toArray();
  }

  static Z count(final int[] exponents) {
    int total = 0;
    for (final int e : exponents) {
      total = Math.addExact(total, e);
    }
    if (total == 0) {
      return Z.ONE;
    }
    final Z[] differences = new Z[total + 1];
    differences[0] = Z.ZERO;
    // Distribute each prime's exponents among k possibly trivial steps.
    for (int k = 1; k <= total; ++k) {
      Z weak = Z.ONE;
      for (final int e : exponents) {
        weak = weak.multiply(Binomial.binomial(k + (long) e - 1, e));
      }
      differences[k] = weak;
    }
    // The kth leading difference removes all chains with a trivial step.
    Z result = Z.ZERO;
    for (int length = differences.length; length > 0; --length) {
      result = result.add(differences[0]);
      for (int k = 1; k < length; ++k) {
        differences[k - 1] = differences[k].subtract(differences[k - 1]);
      }
    }
    return result;
  }

  @Override
  public Z next() {
    ++mN;
    final int[] e = exponents();
    final Z result = count(e);
    // Append 1 to an arbitrary chain not yet ending there, or remove it.
    return mEndAtOne || e.length == 0 ? result : result.multiply2();
  }
}
