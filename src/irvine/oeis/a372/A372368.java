package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A372368 a(1) = 1. Thereafter, if A007947(a(n-1)) is a term in A002110, a(n) is the smallest prime not already in the sequence. Otherwise a(n) is the smallest novel multiple of p, the greatest prime &lt; g = gpf(a(n-1)).
 * @author Gregory Morse
 */
public class A372368 extends LeastUnusedMultipleSequence {

  private Z mPrime = Z.TWO;

  protected Z factor(final Z n, final Z greatest, final Z missing) {
    return Functions.PREV_PRIME.z(greatest);
  }

  /** Construct the sequence. */
  public A372368() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z g = Functions.GPF.z(j);
    final Z missing = firstMissingPrime(j);
    if (missing.compareTo(g) > 0) {
      while (used(mPrime)) {
        mPrime = Functions.NEXT_PRIME.z(mPrime);
      }
      return mPrime;
    }
    return multiple(factor(j, g, missing));
  }
}
