package irvine.oeis.a165;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A165340 Triangle read by rows: T(n,0) = smallest number m such that A165331(m)=n and A165330(m)=153; T(n,k+1) = sum of cubes of digits of T(n,k), 0&lt;=k&lt;n.
 * @author Gregory Morse
 */
public class A165340 extends Triangle {

  private final ArrayList<Z> mLeast = new ArrayList<>();

  /** Construct the sequence. */
  public A165340() {
    mLeast.add(Z.ZERO);
  }

  private Z first(final int n) {
    if (n == 0) {
      return Z.valueOf(153);
    }
    // Its digit-cube sum is at least the previous row's first term.
    if (get(n - 1, 0).compareTo(729L * Integer.MAX_VALUE) > 0) {
      throw new ArithmeticException("Number of decimal digits exceeds Integer.MAX_VALUE");
    }
    // The least preimage has no zero digit. Append each possible last digit to the least prefix.
    Z best = null;
    long limit = Long.MAX_VALUE;
    for (int s = 1; s <= limit; ++s) {
      if (s == mLeast.size()) {
        Z min = null;
        for (int d = 1; d * d * d <= s && d <= 9; ++d) {
          final Z t = mLeast.get(s - d * d * d).multiply(10).add(d);
          if (min == null || t.compareTo(min) < 0) {
            min = t;
          }
        }
        mLeast.add(min);
      }
      final Z candidate = mLeast.get(s);
      if ((best == null || candidate.compareTo(best) < 0) && A165330.orbit(s, true) == n - 1 && A165330.orbit(s, false) == 153) {
        best = candidate;
        // A smaller preimage cannot have more digits, and each digit contributes at most 9^3.
        limit = 729 * Functions.DIGIT_LENGTH.l(best);
      }
    }
    return best;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? first(n) : Functions.DIGIT_SUM_CUBES.z(get(n, k - 1));
  }
}
