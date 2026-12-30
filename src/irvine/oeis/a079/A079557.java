package irvine.oeis.a079;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A079557 Numerator for global rational approximations.
 * @author Gregory Morse
 */
public class A079557 extends Sequence1 {

  private final List<Z> mDenominators = new ArrayList<>();
  private Z mN = Z.ONE;

  private boolean accept(final Z n) {
    for (final Z a : mDenominators) {
      if (!a.gcd(n).isOne()) {
        return false;
      }
    }
    // A grid of denominator n separates every pair i/a < j/b iff
    // n = a*x + b*y with x,y positive: use (i*x+j*y)/n. Necessity
    // follows by choosing a*j-b*i = 1 and solving for x and y.
    for (int i = mDenominators.size() - 1; i > 0; --i) {
      final Z a = mDenominators.get(i);
      for (int j = i - 1; j >= 0; --j) {
        final Z b = mDenominators.get(j);
        final Z y = n.multiply(b.modInverse(a)).mod(a);
        if (b.multiply(y).compareTo(n) >= 0) {
          return false;
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!accept(mN));
    mDenominators.add(mN);
    return mN;
  }
}
