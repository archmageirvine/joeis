package irvine.oeis.a403;

import java.util.TreeMap;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403710 Generalized superior highly composite numbers for sigma_{-2}: integers k &gt; 1 for which there is an e &gt; 0 such that sigma_{-2}(k)/k^e &gt;= sigma_{-2}(m)/m^e for all m &gt;= 1.
 * @author Gregory Morse
 */
public class A403710 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeMap<CR, Z> mQueue = new TreeMap<>();
  private final int mPower;
  private Z mNext = Z.TWO;
  private Z mProduct = Z.ONE;

  /**
   * Construct the sequence.
   * @param power exponent of the reciprocal divisors
   */
  protected A403710(final int power) {
    mPower = power;
    insert(mNext, Z.ONE);
  }

  /** Construct the sequence. */
  public A403710() {
    this(2);
  }

  // At p^a the next marginal gain is log(1 + 1/(p^s + ... + p^((a+1)s)))/log(p).
  private void insert(final Z p, final Z sum) {
    final CR gain = CR.valueOf(new Q(Z.ONE, sum.multiply(p.pow(mPower)))).add(CR.ONE).log();
    mQueue.put(gain.divide(CR.valueOf(p).log()), p);
  }

  @Override
  public Z next() {
    final Z p = mQueue.pollLastEntry().getValue();
    if (p.equals(mNext)) {
      mNext = mPrime.nextPrime(mNext);
      insert(mNext, Z.ONE);
    }
    mProduct = mProduct.multiply(p);
    Z sum = Z.ONE;
    final Z q = p.pow(mPower);
    for (Z t = mProduct; t.mod(p).isZero(); t = t.divide(p)) {
      sum = sum.multiply(q).add(1);
    }
    insert(p, sum);
    return mProduct;
  }
}
