package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A154439 Permutation of nonnegative integers induced by Basilica group generating wreath recursion: a = (1,b), b = s(1,a), starting from the inactive (fixing) state a.
 * @author Gregory Morse
 */
public class A154439 extends Sequence0 {

  private final boolean mSwap;
  private final boolean mRight;
  private Z mN = Z.NEG_ONE;

  /** Construct the sequence. */
  public A154439() {
    this(false, true);
  }

  /**
   * Construct the permutation.
   * @param swap start in the swapping state
   * @param right recurse on the right branch
   */
  protected A154439(final boolean swap, final boolean right) {
    mSwap = swap;
    mRight = right;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z result = mN;
    boolean swap = mSwap;
    for (int k = mN.bitLength() - 2; k >= 0; --k) {
      if (swap) {
        result = result.flipBit(k);
      }
      if (mN.testBit(k) != mRight) {
        break;
      }
      swap = !swap;
    }
    return result;
  }
}
