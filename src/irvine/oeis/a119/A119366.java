package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001263;

/**
 * A119366 Number of rooted planar n-trees whose number of leaves is equal to 1 modulo 3.
 * @author Gregory Morse
 */
public class A119366 extends Sequence0 {

  private final A001263 mNarayana = new A001263();
  private final int mResidue;
  private long mN = -1;

  protected A119366(final int residue) {
    mResidue = residue;
  }

  /** Construct the sequence. */
  public A119366() {
    this(1);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (long k = mResidue; k <= mN; k += 3) {
      sum = sum.add(mNarayana.a(mN, k));
    }
    return sum;
  }
}
