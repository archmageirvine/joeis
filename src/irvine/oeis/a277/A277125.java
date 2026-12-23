package irvine.oeis.a277;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277125 Integers d such that the Diophantine equation p^x - 2^y = d has more than one solution in positive integers (x, y), where p is a positive prime number. Terms sorted first after increasing size of p, then in increasing order.
 * @author Georg Fischer
 */
public class A277125 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mValues = new TreeSet<>();
  private Z mP = Z.TWO;

  // Find b such that |X*log2(p)-Y| > 2^-b for 0 < X < 2^k.
  // For the rational approximation a/2^b, Euclid gives the smallest
  // absolute remainder with denominator below 2^k (best approximations
  // of the second kind). Allow for less than X units of rounding error.
  private static int separation(final Z p, final int k) {
    final Z limit = Z.ONE.shiftLeft(k);
    final CR log = CR.valueOf(p).log2();
    for (int b = 3 * k; ; b = Math.multiplyExact(b, 2)) {
      final Z scale = Z.ONE.shiftLeft(b);
      Z u = scale;
      Z v = log.getApprox(-b).mod(scale);
      Z prev = Z.ZERO;
      Z q = Z.ONE;
      while (!v.isZero()) {
        final Z[] qr = u.divideAndRemainder(v);
        final Z next = qr[0].multiply(q).add(prev);
        if (next.compareTo(limit) >= 0) {
          if (v.compareTo(limit) > 0) {
            return b;
          }
          break;
        }
        prev = q;
        q = next;
        u = v;
        v = qr[1];
      }
    }
  }

  // Write p^X-2^Y = p^x-2^y with X>x, Y>y, M=max(X,Y).
  // By lifting exponents, x <= v_p(2^(p-1)-1)+log2(M), and
  // y <= 2L+log2(M), where L is the bit length of p.
  private static int bound(final Z p) {
    final int l = p.bitLength();
    final int k = 64 + 4 * l;
    int valuation = 1;
    for (Z m = p.square(); Z.TWO.modPow(p.subtract(1), m).isOne(); m = m.multiply(p)) {
      ++valuation;
    }
    // Matveev's bound with two rational bases gives
    // ln|p^X/2^Y-1| > -10^9 L (1+ln M). Since 2^Y >= 2^(M-1)
    // and valuation < p, this rules out M >= 2^k. Now the difference
    // of the smaller powers is below 2^h. Apply the sharper separation
    // bound, using |log2(t)| <= 4|t-1| for 1/2 <= t <= 2.
    final int h = Math.multiplyExact(l, k + valuation + 2);
    return Math.addExact(h, separation(p, k) + 3);
  }

  private void search() {
    final int max = bound(mP);
    Z high = mP;
    for (int x = 2; x <= max; ++x) {
      high = high.multiply(mP);
      for (Z low = mP; low.compareTo(high) < 0; low = low.multiply(mP)) {
        // A difference of powers of two determines the lower power
        // uniquely by its trailing zeros.
        final Z diff = high.subtract(low);
        final Z power = Z.ONE.shiftLeft(diff.getLowestSetBit());
        if (diff.add(power).bitCount() == 1) {
          mValues.add(low.subtract(power));
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mValues.isEmpty()) {
      // The intended bases are odd primes; p=2 would give d=0.
      mP = mPrime.nextPrime(mP);
      search();
    }
    return mValues.pollFirst();
  }
}
