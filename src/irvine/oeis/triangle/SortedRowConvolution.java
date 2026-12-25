package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Repeated convolution and sorting of a row with a fixed kernel.
 * @author Gregory Morse
 */
public class SortedRowConvolution extends BaseTriangle {
  private final int[] mKernel;
  private final List<Z[]> mCoefficients = new ArrayList<>(List.<Z[]>of(new Z[] {Z.ONE}));

  /**
   * Construct the rows for the stated convolution weights.
   * @param kernel convolution weights
   */
  protected SortedRowConvolution(final int... kernel) {
    super(0, 0, 0, n -> (kernel.length - 1) * n + 1);
    mKernel = kernel.clone();
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    while (mCoefficients.size() <= n) {
      final Z[] previous = mCoefficients.get(mCoefficients.size() - 1);
      final Z[] row = new Z[previous.length + mKernel.length - 1];
      Arrays.fill(row, Z.ZERO);
      for (int j = 0; j < previous.length; ++j) {
        for (int i = 0; i < mKernel.length; ++i) {
          row[j + i] = row[j + i].add(previous[j].multiply(mKernel[i]));
        }
      }
      Arrays.sort(row);
      mCoefficients.add(row);
    }
    return mCoefficients.get(n)[k];
  }
}
