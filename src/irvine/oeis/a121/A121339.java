package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A121339 Periodic part of continued fraction for square roots of integers.
 * @author Gregory Morse
 */
public class A121339 extends AbstractSequence {

  private final boolean mIncludeRoot;
  private long mN;
  private long[] mTerms = new long[0];
  private int mIndex = 0;

  /**
   * Construct the rows.
   * @param offset first index
   * @param includeRoot include the integer part of each square root
   */
  protected A121339(final int offset, final boolean includeRoot) {
    super(offset);
    mIncludeRoot = includeRoot;
  }

  /** Construct the sequence. */
  public A121339() {
    this(2, false);
  }

  @Override
  public Z next() {
    while (mIndex == mTerms.length) {
      mTerms = SquareRootPeriod.terms(++mN).toArray();
      mIndex = 0;
      if (mIncludeRoot) {
        return Functions.SQRT.z(mN);
      }
    }
    return Z.valueOf(mTerms[mIndex++]);
  }
}
