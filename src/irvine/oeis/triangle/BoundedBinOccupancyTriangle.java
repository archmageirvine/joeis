package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Ways to assign distinguishable balls to labeled bins of bounded capacity.
 * @author Gregory Morse
 */
public class BoundedBinOccupancyTriangle extends LambdaTable {

  /**
   * Construct the array with each row starting at one ball.
   * @param capacity the maximum number of balls in each bin
   */
  public BoundedBinOccupancyTriangle(final int capacity) {
    super(1, 1, n -> new Integer[] {1, Math.multiplyExact(n, capacity)}, new Counts(capacity)::get);
  }

  private static final class Counts extends MemoryFunctionInt2<Z> {
    private final int mCapacity;

    private Counts(final int capacity) {
      mCapacity = capacity;
    }

    @Override
    protected Z compute(final int bins, final int balls) {
      if (balls == 0) {
        return Z.ONE;
      }
      if (balls > (long) bins * mCapacity) {
        return Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int j = 0; j <= Math.min(mCapacity, balls); ++j) {
        total = total.add(Binomial.binomial(balls, j).multiply(get(bins - 1, balls - j)));
      }
      return total;
    }
  }
}
