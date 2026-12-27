package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a054.A054523;

/**
 * A228094 Triangle starting at row 3 read by rows of the number of permutations in the n-th Dihedral group which are the product of k disjoint cycles, d(n,k), n &gt;= 3, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A228094 extends AbstractSequence {

  private final A054523 mRotations = new A054523();
  private int mN = 3;
  private int mK = 0;

  /** Construct the sequence. */
  public A228094() {
    super(3);
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    final int half = mN / 2;
    final int reflected = (mN & 1) == 1
      ? (mK == half + 1 ? mN : 0)
      : (mK == half || mK == half + 1 ? half : 0);
    return mRotations.a(mN, mK).add(reflected);
  }
}
