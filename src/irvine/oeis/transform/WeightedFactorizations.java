package irvine.oeis.transform;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;

/**
 * Sum products of weights over unordered factorizations into factors greater than one.
 * @author Gregory Morse
 */
public class WeightedFactorizations extends AbstractSequence implements DirectSequence {

  /** How to treat repeated factors. */
  public enum Mode {
    /** Each occurrence contributes its full weight. */
    UNRESTRICTED,
    /** No factor may occur twice. */
    DISTINCT,
    /** Each occurrence must use a different choice for that factor. */
    WITHOUT_REPLACEMENT
  }

  private final DirectSequence mWeights;
  private final Mode mMode;
  private long mN;

  /**
   * Construct the transform.
   * @param offset first index
   * @param weights number of choices for each factor, indexed by its value
   * @param mode treatment of repetitions
   */
  protected WeightedFactorizations(final int offset, final Sequence weights, final Mode mode) {
    super(offset);
    mN = offset - 1;
    mWeights = DirectSequence.create(weights);
    mMode = mode;
  }

  private Z count(final Z n, final Z[] divisors, final int first, final int used) {
    if (first >= divisors.length || divisors[first].compareTo(n) > 0) {
      return Z.ZERO;
    }
    Z total = mWeights.a(n).subtract(divisors[first].equals(n) ? used : 0);
    for (int k = first; k < divisors.length; ++k) {
      final Z d = divisors[k];
      final Z[] qr = n.divideAndRemainder(d);
      if (qr[0].compareTo(d) < 0) {
        break;
      }
      if (qr[1].isZero()) {
        // Only the least remaining divisor can have been chosen already.
        final int taken = k == first ? used : 0;
        final Z choices = mWeights.a(d).subtract(taken);
        if (!choices.isZero()) {
          total = total.add(choices.multiply(count(qr[0], divisors, mMode == Mode.DISTINCT ? k + 1 : k,
            mMode == Mode.WITHOUT_REPLACEMENT ? taken + 1 : 0)));
        }
      }
    }
    return total;
  }

  @Override
  public Z a(final Z n) {
    return n.isOne() ? Z.ONE : count(n, Jaguar.factor(n).divisorsSorted(), 1, 0);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
