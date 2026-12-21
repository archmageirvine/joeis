package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Sequences defined recursively from the WEIGH transform of their own terms.
 * @author Gregory Morse
 */
public abstract class SelfWeighSequence extends EulerTransform {

  /** Terms indexed from one, before the conversion to Euler exponents. */
  protected final List<Z> mTerms = new ArrayList<>();

  /** Construct the sequence. */
  protected SelfWeighSequence() {
    super(1);
    mTerms.add(Z.ZERO);
  }

  /**
   * Compute the current term from earlier terms and their transform.
   * @param sets number of sets of size at least two with total weight n
   * @return the current term
   */
  protected abstract Z term(final Z sets);

  /** Sum of the transformed terms at proper divisors of n. */
  protected Z properDivisorSum(final int n) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.intValueExact() < n) {
        sum = sum.add(mBs.get(d.intValueExact()));
      }
    }
    return sum;
  }

  /** Convolve the terms and the transformed terms at weight n-1. */
  protected Z convolution(final boolean singletons) {
    Z sum = Z.ZERO;
    for (int j = 1; j < mN - 1; ++j) {
      final Z choices = singletons ? mBs.get(j) : mBs.get(j).subtract(mTerms.get(j));
      sum = sum.add(mTerms.get(mN - 1 - j).multiply(choices));
    }
    return sum;
  }

  @Override
  protected Z advance() {
    // (1+x^k) = (1-x^(2k))/(1-x^k). Omit the unknown singleton at n.
    return (mN & 1) == 0 ? mTerms.get(mN / 2).negate() : Z.ZERO;
  }

  @Override
  public Z next() {
    final Z sets = super.next();
    final Z t = term(sets);
    mTerms.add(t);
    // Include the singletons in the transform used at subsequent weights.
    mAs.set(mN, mAs.get(mN).add(t));
    mBs.set(mN, sets.add(t));
    mCs.set(mN, mCs.get(mN).add(t.multiply(mN)));
    return t;
  }
}
