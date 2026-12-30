package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A038382 Number of perifusenes with one internal vertex.
 * @author Gregory Morse
 */
public class A038382 extends Sequence0 {

  private final boolean mAll;
  private int mN = -4;

  protected A038382(final boolean all) {
    mAll = all;
  }

  /** Construct the sequence. */
  public A038382() {
    this(false);
  }

  // An unbranched appendage of length k has 3^(k-1) turn words.
  private static Z words(final int k) {
    return Z.THREE.pow(k - 1);
  }

  @Override
  public Z next() {
    if (++mN <= 0) {
      return Z.ZERO;
    }
    // Three sites on the core, each empty or bearing an appendage
    // in either orientation. Count one, two or three occupied sites.
    Z sum = words(mN).multiply(3);
    if (mN >= 2) {
      sum = sum.add(words(mN - 1).multiply(6L * (mN - 1)));
    }
    if (mN >= 3) {
      sum = sum.add(words(mN - 2).multiply(2L * (mN - 1) * (mN - 2)));
    }
    // Burnside for D3, or exclude the fixed words for symmetry C_s.
    if ((mN & 1) == 0) {
      sum = sum.signedAdd(mAll, words(mN / 2).multiply(3));
    }
    if (mN % 3 == 0) {
      sum = sum.add(words(mN / 3).multiply(mAll ? 2 : -1));
    }
    return sum.divide(3);
  }
}
