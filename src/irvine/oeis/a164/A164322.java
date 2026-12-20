package irvine.oeis.a164;

import java.util.TreeSet;

import irvine.math.function.Function1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a002.A002473;

/**
 * A164322 Numbers m such that m = prime(P) + sigma(P), where P is product of digits of m.
 * @author Georg Fischer
 */
public class A164322 extends Sequence1 {

  // The 70-digit upper bound in A164322 also applies to the smaller summands.
  private static final Z LIMIT = Z.NINE.pow(70);
  private final Function1 mFunction;
  private final A002473 mProducts = new A002473();
  private final A000040 mPrimes = new A000040();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mIndex = Z.ZERO;
  private Z mPrime = Z.ZERO;

  protected A164322(final Function1 function) {
    mFunction = function;
  }

  /** Construct the sequence. */
  public A164322() {
    this(Functions.SIGMA1);
  }

  @Override
  public Z next() {
    // Digit products are 7-smooth. Every unseen candidate exceeds the current prime.
    while (mPending.isEmpty() || mPrime.compareTo(mPending.first()) < 0) {
      final Z p = mProducts.next();
      if (p.compareTo(LIMIT) > 0) {
        break;
      }
      while (mIndex.compareTo(p) < 0) {
        mPrime = mPrimes.next();
        mIndex = mIndex.add(1);
      }
      final Z m = mPrime.add(mFunction.z(p));
      if (Functions.DIGIT_PRODUCT.z(m).equals(p)) {
        mPending.add(m);
      }
    }
    return mPending.pollFirst();
  }
}
