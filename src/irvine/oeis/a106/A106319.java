package irvine.oeis.a106;

import java.util.ArrayList;
import java.util.TreeMap;
import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.Sequence1;

/**
 * A106319 Values a of a Bhaskara pair (a,b), a&lt;=b, sorted by value of b. A Bhaskara pair (a,b) is such that a^2 + b^2 = X^3 and a^3 + b^3 = Y^2.
 * @author Gregory Morse
 */
public class A106319 extends Sequence1 {

  private final boolean mTwins;
  private final boolean mLarger;
  private final TreeMap<Z, TreeSet<Z>> mPairs = new TreeMap<>();
  private long mX = 0;

  protected A106319(final boolean twins, final boolean larger) {
    mTwins = twins;
    mLarger = larger;
  }

  /** Construct the sequence. */
  public A106319() {
    this(true, false);
  }

  private void search(final long x) {
    // By unique factorization in Z[i], a number of norm x^3 splits
    // into three of norm x: distribute the split prime factors among
    // the three, with inert primes and 1+i forced. Ignore units.
    final ArrayList<Zi> factors = new ArrayList<>();
    for (long u = 1; u <= x / u; ++u) {
      final long t = x - u * u;
      final long v = Functions.SQRT.l(t);
      if (v * v == t) {
        factors.add(new Zi(Z.valueOf(u), Z.valueOf(v)));
      }
    }
    for (int i = 0; i < factors.size(); ++i) {
      for (int j = 0; j <= i; ++j) {
        final Zi p = factors.get(i).multiply(factors.get(j));
        for (int k = 0; k <= j; ++k) {
          final Zi z = p.multiply(factors.get(k));
          final Z r = z.re().abs();
          final Z s = z.im().abs();
          if (!r.isZero() && !s.isZero() && (mTwins || !r.equals(s)) && r.pow(3).add(s.pow(3)).isSquare()) {
            mPairs.computeIfAbsent(r.max(s), key -> new TreeSet<>()).add(r.min(s));
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    // Any unseen pair has 2*b^2 >= (x+1)^3.
    while (mPairs.isEmpty() || mPairs.firstKey().square().multiply2().compareTo(Z.valueOf(mX + 1).pow(3)) >= 0) {
      search(++mX);
    }
    final Z b = mPairs.firstKey();
    final TreeSet<Z> values = mPairs.get(b);
    final Z a = values.pollFirst();
    if (values.isEmpty()) {
      mPairs.remove(b);
    }
    return mLarger ? b : a;
  }
}
