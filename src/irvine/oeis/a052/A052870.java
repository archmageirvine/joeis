package irvine.oeis.a052;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A052870 First differences of A052829.
 * @author Sean A. Irvine
 */
public class A052870 extends EulerTransform {

  private final List<Z> mSums = new ArrayList<>(List.of(Z.ZERO));

  /** Construct the sequence. */
  public A052870() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    // The exponent of (1 + x^n) is the sum of the first n terms.
    final Z sum = mSums.get(mN - 1).add(mN == 1 ? Z.ONE : mBs.get(mN - 1));
    mSums.add(sum);
    return (mN & 1) == 0 ? sum.subtract(mSums.get(mN / 2)) : sum;
  }
}
