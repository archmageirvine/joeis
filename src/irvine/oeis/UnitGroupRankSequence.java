package irvine.oeis;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Moduli whose unit group has a specified minimum number of nontrivial cyclic factors.
 * @author Gregory Morse
 */
public class UnitGroupRankSequence extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mQueue = new TreeSet<>();

  /**
   * Construct the sequence for a rank of at least two.
   * @param rank required rank
   */
  protected UnitGroupRankSequence(final int rank) {
    mQueue.add(oddPrimorial(rank));
    mQueue.add(oddPrimorial(rank - 1).shiftLeft(2));
    mQueue.add(oddPrimorial(rank - 2).shiftLeft(3));
  }

  private Z oddPrimorial(final int count) {
    Z product = Z.ONE;
    Z p = Z.TWO;
    for (int i = 0; i < count; ++i) {
      p = mPrime.nextPrime(p);
      product = product.multiply(p);
    }
    return product;
  }

  @Override
  public Z next() {
    final Z n = mQueue.pollFirst();
    final FactorSequence fs = Jaguar.factor(n);
    final int twos = fs.getExponent(Z.TWO);
    if (twos == 0 || twos >= 3) {
      mQueue.add(n.multiply2());
    }
    for (final Z p : fs.toZArray()) {
      if (!Z.TWO.equals(p)) {
        mQueue.add(n.multiply(p));
        final Z q = mPrime.nextPrime(p);
        if (fs.getExponent(q) == 0) {
          final int e = fs.getExponent(p);
          mQueue.add(n.divide(p.pow(e)).multiply(q.pow(e)));
        }
      }
    }
    return n;
  }
}
