package irvine.oeis.transform;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.function.Supplier;

import irvine.factor.util.ArithmeticDerivativePreimage;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Sorted preimages of an increasing sequence of arithmetic derivatives greater than 1.
 * @author Gregory Morse
 */
public class ArithmeticDerivativePreimages extends Sequence1 {

  private final Supplier<Sequence> mTargets;
  private Z mUpper = Z.ONE;
  private Iterator<Z> mTerms = Collections.emptyIterator();

  /**
   * Construct the ordered preimages.
   * @param targets supplies a fresh sequence of derivative values greater than 1
   */
  protected ArithmeticDerivativePreimages(final Supplier<Sequence> targets) {
    mTargets = targets;
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final Z lower = mUpper;
      mUpper = mUpper.multiply2();
      // D(n)/n is a sum of at most floor(log2(n)) reciprocals of primes.
      final Z maxTarget = mUpper.multiply(mUpper.bitLength() - 1).divide2();
      final TreeSet<Z> values = new TreeSet<>();
      final Sequence targets = mTargets.get();
      Z t;
      while ((t = targets.next()) != null && t.compareTo(maxTarget) <= 0) {
        ArithmeticDerivativePreimage.search(t, lower, mUpper, values::add);
      }
      mTerms = values.iterator();
    }
    return mTerms.next();
  }
}
