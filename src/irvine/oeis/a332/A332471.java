package irvine.oeis.a332;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A332471 Numbers a(n) which count the linear extensions of the zigzag poset Z of length 2n where each minimal element in Z additionally covers a new element.
 * @author Gregory Morse
 */
public class A332471 extends Sequence1 {

  private final int mWidth;
  private final ArrayList<Z> mCounts = new ArrayList<>();
  private final ArrayList<Z> mWeights = new ArrayList<>();

  /**
   * Construct the sequence for a decorated zigzag.
   * @param width number of elements per valley-peak block
   */
  protected A332471(final int width) {
    mWidth = width;
    mCounts.add(Z.ONE);
    mWeights.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A332471() {
    this(3);
  }

  @Override
  public Z next() {
    // First-row expansion of the Hessenberg determinant, scaled by (width*n)!.
    final int n = mCounts.size();
    Z weight = mWeights.get(n - 1);
    for (int j = 1; j <= mWidth - 2; ++j) {
      weight = weight.multiply(mWidth * (n - 1L) + j);
    }
    mWeights.add(weight);
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) != 0, Binomial.binomial(mWidth * n, mWidth * k).multiply(mWeights.get(k)).multiply(mCounts.get(n - k)));
    }
    mCounts.add(sum);
    return sum;
  }
}
