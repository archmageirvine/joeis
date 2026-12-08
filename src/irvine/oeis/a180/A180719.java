package irvine.oeis.a180;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A180719 Logarithmic derivative of A180718.
 * @author Gregory Morse
 */
public class A180719 extends Sequence1 {

  /** Construct the sequence. */
  public A180719() {
    super();
  }

  private final ArrayList<Z> mPrevious = new ArrayList<>(List.of(Z.ZERO));
  private final ArrayList<Z> mCurrent = new ArrayList<>(List.of(Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    mPrevious.add(Z.ZERO);
    mCurrent.add(Z.ONE);
    Z total = Z.ONE;
    for (int j = (mN + 2) / 3; j < mN; ++j) {
      final long k = mN - j;
      final long r = k - 1;
      // The symmetric square of the binomial-square polynomial's
      // differential equation gives this coefficient recurrence.
      final Z a = Z.valueOf(2 * (r - j)).multiply(r * (r - 2L * j) - j);
      final Z b = Z.valueOf(2L * j - k + 2).pow(3);
      final Z c = a.multiply(mCurrent.get(j)).add(b.multiply(mPrevious.get(j))).divide(Z.valueOf(k).pow(3));
      mPrevious.set(j, mCurrent.set(j, c));
      total = total.add(c.multiply(mN).divide(j));
    }
    return total;
  }
}
