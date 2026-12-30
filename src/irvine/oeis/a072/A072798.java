package irvine.oeis.a072;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a069.A069787;

/**
 * A072798 Self-inverse permutation of nonnegative integers obtained by contracting the permutation A069787 induced by the telescoping Catalan bijection DeepRev1CarSide.
 * @author Gregory Morse
 */
public class A072798 extends A069787 {

  private int mN = 0;
  private int mLevel = 0;
  private int mLimit = 1;
  private Z mSkipped = Z.ZERO;

  @Override
  public Z next() {
    // Each Catalan block repeats the previous block as a prefix, up to translation.
    while (mN == mLimit) {
      for (int k = 0; k < mLimit; ++k) {
        super.next();
      }
      mSkipped = mSkipped.add(mLimit);
      mLimit = Functions.CATALAN.z(++mLevel).intValueExact();
    }
    ++mN;
    return super.next().subtract(mSkipped);
  }
}
