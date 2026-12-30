package irvine.oeis.a328;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328897 Odd numbers k &gt; 1 such that A005179(k-1) &gt; A005179(k) &lt; A005179(k+1).
 * @author Gregory Morse
 */
public class A328897 extends Sequence1 {

  private final Map<Integer, Z> mOdd = new HashMap<>();
  private int mN = 1;

  // For a positive int there are at most 30 prime factors with multiplicity.
  // A composite exponent-plus-one d = uv with u >= 7 cannot occur in a
  // minimum: splitting off v saves at least 2^(u(v-1)) and costs at most
  // prime(30)^(v-1). Thus d <= 36 or d is prime. If the largest prime
  // factor exceeds 36 it supplies the exponent of 2 directly.
  private int factor(final int n) {
    final int p = Functions.GPF.i(n);
    return p > 36 ? p : 1;
  }

  private Z reduced(final int n, final int p) {
    return p == 1 ? DivisorCountMinimum.compute(Z.valueOf(n), 2).value()
      : mOdd.computeIfAbsent(n / p, k -> DivisorCountMinimum.compute(Z.valueOf(k), 3).value());
  }

  private boolean smaller(final int n, final int m) {
    final int p = factor(n);
    final int q = factor(m);
    final Z a = reduced(n, p);
    final Z b = reduced(m, q);
    final long diff = (long) a.bitLength() + p - b.bitLength() - q;
    if (diff != 0) {
      return diff < 0;
    }
    return a.shiftLeft(Math.max(0, p - q)).compareTo(b.shiftLeft(Math.max(0, q - p))) < 0;
  }

  @Override
  public Z next() {
    do {
      mN = Math.addExact(mN, 2);
    } while (!smaller(mN, mN - 1) || !smaller(mN, Math.addExact(mN, 1)));
    return Z.valueOf(mN);
  }
}
