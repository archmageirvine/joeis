package irvine.oeis.a273;

import java.util.ArrayList;
import java.util.function.IntPredicate;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a242.A242027;

/**
 * A273994 Number of endofunctions on [n] whose cycle lengths are Fibonacci numbers.
 * @author Gregory Morse
 */
public class A273994 extends Sequence0 {

  private final IntPredicate mAllowed;
  private final ArrayList<Z> mPerm = new ArrayList<>();

  /**
   * Restrict cycle lengths.
   * @param allowed test for an allowed length
   */
  protected A273994(final IntPredicate allowed) {
    mAllowed = allowed;
  }

  /** Construct the sequence. */
  public A273994() {
    this(Predicates.FIBONACCI::is);
  }

  @Override
  public Z next() {
    final int n = mPerm.size();
    // Choose the cycle containing the first cyclic point.
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    Z ways = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      if (mAllowed.test(j)) {
        sum = sum.add(ways.multiply(mPerm.get(n - j)));
      }
      ways = ways.multiply(n - j);
    }
    mPerm.add(sum);
    return A242027.count(n, mPerm::get);
  }
}
