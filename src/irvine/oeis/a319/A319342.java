package irvine.oeis.a319;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a318.A318881;

/**
 * A319342 a(n) = Product_{d|n, d&lt;n} prime(A318881(d)), where A318881(d) records the prime signature of A000010(d).
 * @author Gregory Morse
 */
public class A319342 extends Sequence1 {

  private final List<Z> mFactors = new ArrayList<>(List.of(Z.ONE));
  private final Sequence mIndices;
  private final int mSubtract;
  private final boolean mProper;
  private final boolean mIncludeOne;

  /**
   * Form products of primes indexed by a sequence on the divisors.
   * @param indices prime indices starting at d = 1
   * @param subtract adjustment to subtract from each index (omit nonpositive indices)
   * @param proper exclude n itself
   * @param includeOne allow the divisor 1
   */
  protected A319342(final Sequence indices, final int subtract, final boolean proper, final boolean includeOne) {
    mIndices = indices;
    mSubtract = subtract;
    mProper = proper;
    mIncludeOne = includeOne;
  }

  /** Construct the sequence. */
  public A319342() {
    this(new A318881(), 0, true, true);
  }

  @Override
  public Z next() {
    final int n = mFactors.size();
    final int index = mIndices.next().intValueExact() - mSubtract;
    mFactors.add(index <= 0 ? Z.ONE : Functions.PRIME.z(index));
    Z product = Z.ONE;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if ((!mProper || d.intValue() < n) && (mIncludeOne || !d.isOne())) {
        product = product.multiply(mFactors.get(d.intValue()));
      }
    }
    return product;
  }
}
