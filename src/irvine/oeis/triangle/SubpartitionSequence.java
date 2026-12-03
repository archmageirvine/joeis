package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Number of subpartitions of successive prefixes of a nondecreasing list of part bounds.
 * @author Gregory Morse
 */
public class SubpartitionSequence extends Sequence0 {

  private final IntFunction<Z> mParts;
  private final List<Z> mTerms = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param parts upper bounds on the parts, in nondecreasing order
   */
  protected SubpartitionSequence(final IntFunction<Z> parts) {
    mParts = parts;
  }

  /**
   * Solve for the coefficient of x^n in the expansion of 1/(1-x)
   * in the basis x^j (1-x)^parts(j).
   * @param n number of parts
   * @param parts upper bounds
   * @param terms the preceding counts
   * @return the number of subpartitions
   */
  public static Z count(final int n, final IntFunction<Z> parts, final IntFunction<Z> terms) {
    Z count = Z.ONE;
    for (int j = 0; j < n; ++j) {
      final int d = n - j;
      final Z contribution = terms.apply(j).multiply(Binomial.binomial(parts.apply(j), d));
      count = (d & 1) == 0 ? count.subtract(contribution) : count.add(contribution);
    }
    return count;
  }

  @Override
  public Z next() {
    final Z count = count(mTerms.size(), mParts, mTerms::get);
    mTerms.add(count);
    return count;
  }
}
