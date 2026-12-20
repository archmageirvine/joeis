package irvine.oeis.a235;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A235368 The smallest number with n representations of the form A*B^A with A, B &gt; 1.
 * @author Georg Fischer
 */
public class A235368 extends Sequence1 {

  private int mN = 0;
  private int mBits;
  private Z mBest;
  private Z mFloor;
  private boolean mUnique;
  private final List<Map<Integer, Integer>> mFactors = new ArrayList<>();
  private boolean[] mShared;

  private void prepare() {
    mFactors.clear();
    mShared = new boolean[mBits + 1];
    for (int k = 0; k <= mBits; ++k) {
      mFactors.add(new HashMap<>());
    }
    for (int p = 2; p <= mBits; ++p) {
      if (mFactors.get(p).isEmpty()) {
        for (int k = p; k <= mBits; k += p) {
          int e = 1;
          for (int t = k / p; t % p == 0; t /= p) {
            ++e;
          }
          mFactors.get(k).put(p, e);
        }
      }
    }
    // If gcd(a,b) = g > 1 for two representations a < b, then b/a
    // is a rational g-th power. Thus b = g*r^g for an integer r >= 2.
    for (int g = 2; (1L << g) <= mBits / g; ++g) {
      for (long r = 2; ; ++r) {
        long b = g;
        for (int i = 0; i < g && b <= mBits; ++i) {
          b *= r;
        }
        if (b > mBits) {
          break;
        }
        mShared[(int) b] = true;
      }
    }
  }

  private void consider(final Map<Integer, Integer> exponents, final long modulus, final int largest) {
    Z value = Z.ONE;
    for (final Map.Entry<Integer, Integer> entry : exponents.entrySet()) {
      value = value.multiply(Z.valueOf(entry.getKey()).pow(entry.getValue()));
      if (value.compareTo(mBest) > 0) {
        return;
      }
    }
    // Every solution is value*t^modulus. Require B > 1, even for the largest A.
    final Z floor = mFloor.max(Z.valueOf(largest));
    if (value.compareTo(floor) <= 0) {
      if (modulus >= mBits) {
        return;
      }
      value = value.multiply(floor.divide(value).root(modulus).add(1).pow(modulus));
    }
    if (value.compareTo(mBest) < 0) {
      mBest = value;
      mUnique = true;
    } else if (value.equals(mBest)) {
      mUnique = false;
    }
  }

  private void search(final int remaining, final int max, final int largest, final Map<Integer, Integer> exponents, final long modulus) {
    if (remaining == 0) {
      consider(exponents, modulus, largest);
      return;
    }
    outer:
    for (int a = remaining + 1; a <= max; ++a) {
      final Map<Integer, Integer> factors = mFactors.get(a);
      final long g = Functions.GCD.l(modulus, a);
      final long period = a / g;
      final long inv = period == 1 ? 0 : LongUtils.modInverse(modulus / g % period, period);
      final Map<Integer, Integer> next = new HashMap<>(exponents);
      for (final int p : factors.keySet()) {
        next.putIfAbsent(p, 0);
      }
      long bits = 0;
      // Merge v_p(value) = v_p(a) (mod a) with all earlier constraints.
      for (final Map.Entry<Integer, Integer> entry : next.entrySet()) {
        final int p = entry.getKey();
        final int e = entry.getValue();
        final int delta = factors.getOrDefault(p, 0) - e;
        if (delta % g != 0) {
          continue outer;
        }
        final long t = Math.floorMod(delta / g * inv, period);
        if (t > (mBits - e) / modulus) {
          continue outer;
        }
        final int power = (int) (e + t * modulus);
        bits += (long) power * (Integer.SIZE - 1 - Integer.numberOfLeadingZeros(p));
        if (bits >= mBits) {
          continue outer;
        }
        entry.setValue(power);
      }
      // For coprime a > b, take p^u || a, q^v || b. Then v*E_p + u*E_q
      // is congruent to uv mod ab and exceeds uv, where E is the solution's
      // valuation. Thus ab < max(u,v)*mBits <= floor(log2(a))*mBits.
      final int bound = mShared[a] ? a - 1 : (int) Math.min(a - 1, (long) mBits * (Integer.SIZE - 1 - Integer.numberOfLeadingZeros(a)) / a);
      search(remaining - 1, Math.min(max, bound), Math.max(a, largest), next, modulus > mBits ? modulus : modulus * period);
    }
  }

  @Override
  public Z next() {
    ++mN;
    mFloor = Z.ZERO;
    for (mBits = 8; ; mBits = Math.multiplyExact(mBits, 2)) {
      prepare();
      final Z limit = Z.ONE.shiftLeft(mBits);
      while (true) {
        mBest = limit;
        search(mN, mBits, 0, Collections.emptyMap(), 1);
        if (mBest.equals(limit)) {
          break;
        }
        // Two distinct subsets witness more than mN representations.
        if (mUnique) {
          return mBest;
        }
        mFloor = mBest;
      }
    }
  }
}
