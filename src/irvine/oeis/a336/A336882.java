package irvine.oeis.a336;

import java.util.ArrayList;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A336882 a(0) = 1; for k &gt;= 0, 0 &lt;= i &lt; 2^k, a(2^k + i) = m_k * a(i), where m_k is the least odd number not in terms 0..2^k - 1.
 * @author Sean A. Irvine
 */
public class A336882 extends Sequence0 implements DirectSequence {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mSquares = new TreeSet<>();
  private final ArrayList<Z> mFactors = new ArrayList<>();
  private Z mP = Z.THREE;
  private Z mN = Z.NEG_ONE;

  private Z nextFactor() {
    // Binary expansion of each prime exponent gives unique subset products
    // of p, p^2, p^4, ... . The least missing odd number is the next such factor.
    final Z f;
    if (mSquares.isEmpty() || mP.compareTo(mSquares.first()) < 0) {
      f = mP;
      mP = mPrime.nextPrime(mP);
    } else {
      f = mSquares.pollFirst();
    }
    mSquares.add(f.square());
    return f;
  }

  @Override
  public Z a(final Z n) {
    Z product = Z.ONE;
    for (int k = 0; k < n.bitLength(); ++k) {
      if (k == mFactors.size()) {
        mFactors.add(nextFactor());
      }
      if (n.testBit(k)) {
        product = product.multiply(mFactors.get(k));
      }
    }
    return product;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
