package irvine.oeis.a284;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.base.RunsBaseSequence;

/**
 * A284579 Carryless base-2 product (A048720) of run lengths in binary representation of n.
 * @author Gregory Morse
 */
public class A284579 extends RunsBaseSequence {

  private final boolean mOnesOnly;

  /** Construct the sequence. */
  public A284579() {
    this(0, false);
  }

  /**
   * Choose the offset and which runs to include.
   * @param offset first sequence index
   * @param onesOnly whether to ignore runs of zeros
   */
  protected A284579(final int offset, final boolean onesOnly) {
    super(offset);
    mOnesOnly = onesOnly;
  }

  @Override
  public Z next() {
    mK = mK.add(1);
    Z prod = Z.ONE;
    final int[] runs = getRunLengths(mK, 2);
    for (int k = 0; k < runs.length; k += mOnesOnly ? 2 : 1) {
      prod = BinaryPolynomial.multiply(prod, Z.valueOf(runs[k]));
    }
    return prod;
  }
}
