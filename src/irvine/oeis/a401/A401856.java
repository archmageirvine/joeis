package irvine.oeis.a401;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A401856 Number of connected unlabeled block graphs on 2n+1 vertices in which every vertex has even degree.
 * @author Gregory Morse
 */
public class A401856 extends Sequence0 {

  private final List<Z> mR = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>(List.of(Z.ZERO));
  private final EulerTransform mRoot = new EulerTransform(0, new LambdaSequence(1, k -> mB.get(k.intValue())), 1);
  private final EulerTransform mM = new EulerTransform(new LambdaSequence(1, k -> (k & 1) == 0 ? Z.ZERO : mR.get(k.intValue() / 2)));
  private int mN = -1;

  @Override
  public Z next() {
    // R contains odd degrees only, and B contains the positive even degrees of M.
    if (++mN > 0) {
      mB.add(mM.next());
    }
    mR.add(mRoot.next());
    Z count = mM.next();
    for (int j = 1; j <= mN; ++j) {
      count = count.subtract(mR.get(mN - j).multiply(mB.get(j)));
    }
    return count;
  }
}
