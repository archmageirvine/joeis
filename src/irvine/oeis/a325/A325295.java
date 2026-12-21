package irvine.oeis.a325;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A325295 E.g.f. A(x) satisfies: Sum_{n&gt;=0} x^n * A(x)^(n*(n+1)/2) = Sum_{n&gt;=0} x^n * exp(n^2*x).
 * @author Gregory Morse
 */
public class A325295 extends Sequence0 {

  private final List<List<Z>> mPowers = new ArrayList<>();
  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // Equate n! times the coefficients of degree n+1. Keep all powers
    // in exponential form, using A*(A^p)' = p*A'*A^p.
    Z sum = Z.ZERO;
    Z falling = Z.ONE;
    for (int k = 1; k <= n + 1; ++k) {
      sum = sum.add(falling.multiply(Z.valueOf(k).pow(2L * (n + 1 - k))));
      falling = falling.multiply(n + 1L - k);
    }
    final List<Z> row = new ArrayList<>();
    row.add(Z.ONE);
    mPowers.add(row);
    falling = Z.ONE;
    for (int k = 2; k <= n + 1; ++k) {
      final int d = n + 1 - k;
      final long p = k * (k + 1L) / 2;
      final List<Z> b = mPowers.get(k - 2);
      if (d > 0) {
        Z c = Z.ZERO;
        Z bin = Z.ONE;
        for (int i = 1; i <= d; ++i) {
          final Z next = bin.multiply(d - i).divide(i);
          final Z factor = bin.multiply(p).subtract(next);
          bin = next;
          c = c.add(factor.multiply(mA.get(i)).multiply(b.get(d - i)));
        }
        b.add(c);
      }
      falling = falling.multiply(d + 1);
      sum = sum.subtract(falling.multiply(b.get(d)));
    }
    mA.add(sum);
    return sum;
  }
}
