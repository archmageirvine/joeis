package irvine.oeis.a356;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A356867 For n &gt;= 1, write n = 3^m + k, where m &gt;= 0 is the greatest power of 3 &lt;= n, and k is in the range 0 &lt;= k &lt; 3^(m+1) - 3^m, then for n such that k=0, a(n)=n, and for n such that k &gt; 0, a(n) is the smallest prime multiple p*a(k), p != 3, that is not already a term.
 * @author Gregory Morse
 */
public class A356867 extends CachedSequence {

  private final Fast mPrimes = new Fast();
  private final Set<Z> mUsed = new HashSet<>();
  private int mPower = 1;

  /** Construct the sequence. */
  public A356867() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    // Update the prefix state in order even when terms are requested out of order.
    while (values().size() < n - 1) {
      a(values().size() + 1);
    }
    if (3L * mPower == n) {
      mPower = n;
    }
    final int k = n - mPower;
    if (k == 0) {
      final Z value = Z.valueOf(n);
      mUsed.add(value);
      return value;
    }
    final Z seed = a(k);
    Z p = Z.TWO;
    while (true) {
      final Z candidate = seed.multiply(p);
      if (mUsed.add(candidate)) {
        return candidate;
      }
      p = Z.TWO.equals(p) ? Z.FIVE : mPrimes.nextPrime(p);
    }
  }
}
