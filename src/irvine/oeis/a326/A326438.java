package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a064.A064839;

/**
 * A326438 Number of subsets of {1..n} such that no two elements have the same sorted prime signature.
 * @author Gregory Morse
 */
public class A326438 extends AbstractSequence {

  private final A064839 mCounts = new A064839();
  private final boolean mMaximal;
  private final boolean mIncludeLast;
  private Z mProduct = Z.ONE;
  private boolean mEmpty;

  /**
   * Construct the subset count.
   * @param maximal require one representative of every signature
   * @param includeLast require the largest available number
   */
  protected A326438(final boolean maximal, final boolean includeLast) {
    super(includeLast ? 1 : 0);
    mMaximal = maximal;
    mIncludeLast = includeLast;
    mEmpty = !includeLast;
  }

  /** Construct the sequence. */
  public A326438() {
    this(false, false);
  }

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return Z.ONE;
    }
    // Only the factor for the signature of n changes.
    final Z choices = mCounts.next().add(mMaximal ? 0 : 1);
    final Z other = choices.equals(Z.ONE) ? mProduct : mProduct.divide(choices.subtract(1));
    mProduct = other.multiply(choices);
    return mIncludeLast ? other : mProduct;
  }
}
