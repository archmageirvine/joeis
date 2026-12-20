package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A135416 a(n) = A036987(n)*(n+1)/2.
 * @author Georg Fischer
 */
public class A135416 extends AbstractSequence {

  private final int mI;
  private final int mJ;
  private long mN = 0;

  /** Construct the sequence. */
  public A135416() {
    this(1, 1, 5);
  }

  /**
   * Generic constructor with parameters for function GS(i,j) of Guy Steele.
   * @param i first parameter of GS
   * @param j second parameter of GS
   */
  public A135416(final int i, final int j) {
    this(0, i, j);
  }

  /**
   * Generic constructor with parameters for function GS(i,j) of Guy Steele.
   * @param offset first index
   * @param i first parameter of GS
   * @param j second parameter of GS
   */
  public A135416(final int offset, final int i, final int j) {
    super(offset);
    mI = i;
    mJ = j;
  }

  @Override
  public Z next() {
    Z t = Z.ONE;
    ++mN;
    for (long bit = Long.highestOneBit(mN) >>> 1; bit != 0; bit >>>= 1) {
      switch ((mN & bit) == 0 ? mI : mJ) {
        case 1:
          t = Z.ZERO;
          break;
        case 2:
          t = Z.ONE;
          break;
        case 3:
          break;
        case 4:
          t = t.add(1);
          break;
        case 5:
          t = t.multiply2();
          break;
        default:
          t = t.multiply2().add(1);
          break;
      }
    }
    return t;
  }
}
