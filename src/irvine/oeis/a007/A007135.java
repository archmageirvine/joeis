package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a001.A001190;

/**
 * A007135 Number of symmetry sites in all planted 1,3-trees with 2n nodes.
 * @author Gregory Morse
 */
public class A007135 extends CachedSequence {

  private final A001190 mTrees = new A001190();
  private final int mMin;

  /**
   * Construct the sequence.
   * @param min minimum size of a branch at a symmetry site
   */
  protected A007135(final int min) {
    super(1);
    mMin = min;
  }

  /** Construct the sequence. */
  public A007135() {
    this(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mTrees.a(k).multiply(a(n - k)));
    }
    // Equal branches contribute a second copy of their sites and one new site at the root.
    if ((n & 1) == 0 && n / 2 >= mMin) {
      sum = sum.add(a(n / 2)).add(mTrees.a(n / 2));
    }
    return sum;
  }
}
