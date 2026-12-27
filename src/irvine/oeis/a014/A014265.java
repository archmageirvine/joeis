package irvine.oeis.a014;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransformUtils;

/**
 * A014265 Number of trees on n nodes with forbidden limbs.
 * @author Sean A. Irvine
 */
public class A014265 extends Sequence0 {

protected int mN = -1;
  private final ArrayList<Z> mB = new ArrayList<>();
  private final ArrayList<Z> mE = new ArrayList<>();

  @Override
  public Z next() {
    ++mN;
    if (mN == 0) {
      mB.add(Z.ZERO);
      return Z.ZERO;
    }
    // B = x*(1-x^4)^2 * E, where E is the Euler transform of B.
    final Z e = mN == 1 ? Z.ONE : EulerTransformUtils.eulerTransform(mB.subList(1, mN), mN - 1);
    mE.add(e);
    Z b = e;
    if (mN >= 5) {
      b = b.subtract(mE.get(mN - 5).multiply2());
    }
    if (mN >= 9) {
      b = b.add(mE.get(mN - 9));
    }
    mB.add(b);
    Z pairs = (mN & 1) == 0 ? mB.get(mN / 2).negate() : Z.ZERO;
    for (int j = 1; j < mN; ++j) {
      pairs = pairs.add(mB.get(j).multiply(mB.get(mN - j)));
    }
    return b.subtract(pairs.divide2()).add(mN == 5 ? 1 : 0);
  }
}
