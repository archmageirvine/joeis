package irvine.oeis.a058;

import java.util.ArrayList;
import java.util.List;

import irvine.math.LabelledLattices;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A058804 Number of labeled vertically indecomposable lattices with a fixed bottom.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A058804 extends Sequence0 {

  private Sequence mRest;
  private final List<Z> mAll = new ArrayList<>();
  private final List<Z> mIndecomposable = new ArrayList<>();
  protected int mN = -2;

  private Z fixedBottom(final int n) {
    // Slow labelled lattice counts computed with LabelledLattices.count(n).
    if (n == 15) {
      return new Z("139627532137612581090").divide(n);
    }
    if (n == 16) {
      return new Z("21788453795572514675760").divide(n);
    }
    if (n == 17) {
      return new Z("3840596246648027262079472").divide(n);
    }
    if (n < 15) {
      return LabelledLattices.count(n).divide(n);
    }
    if (mRest == null) {
      mRest = new A058164().skip(n - 1);
    }
    return mRest.next();
  }

  @Override
  public Z next() {
    if (++mN < 0) {
      return Z.ONE;
    }
    // Remove vertical decompositions by choosing the labels in the first
    // indecomposable factor. The corresponding e.g.f. is 1 - 1/B(x).
    Z count = fixedBottom(mN + 1);
    mAll.add(count);
    for (int k = 1; k < mN; ++k) {
      count = count.subtract(Binomial.binomial(mN, k).multiply(mIndecomposable.get(k)).multiply(mAll.get(mN - k)));
    }
    mIndecomposable.add(count);
    return count;
  }
}
