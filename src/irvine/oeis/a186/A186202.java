package irvine.oeis.a186;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A186202 The maximal set of disjoint prime cycle permutations on n elements which generate unique subgroups of S(n).
 * @author Gregory Morse
 */
public class A186202 extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private final boolean mAlternating;
  private final boolean mWeighted;
  private int mN = 0;

  /** Construct the sequence. */
  public A186202() {
    this(false, false);
  }

  /**
   * Construct the prime-order cyclic subgroup count.
   * @param alternating restrict to even permutations
   * @param weighted weight each subgroup by its order
   */
  protected A186202(final boolean alternating, final boolean weighted) {
    mAlternating = alternating;
    mWeighted = weighted;
  }

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (long prime = 2; prime <= mN; prime = mPrimes.nextPrime(prime)) {
      final int p = (int) prime;
      final Z cycleOrders = Functions.FACTORIAL.z(p - 1);
      Z permutations = Z.ONE;
      Z all = Z.ZERO;
      for (int j = 1, unused = mN; unused >= p; ++j, unused -= p) {
        permutations = permutations.multiply(Binomial.binomial(unused, p)).multiply(cycleOrders).divide(j);
        if (!mAlternating || p != 2 || (j & 1) == 0) {
          all = all.add(permutations);
        }
      }
      final Z subgroups = all.divide(p - 1);
      total = total.add(mWeighted ? subgroups.multiply(p) : subgroups);
    }
    return total;
  }
}
