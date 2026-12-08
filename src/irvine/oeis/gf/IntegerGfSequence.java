package irvine.oeis.gf;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.z.Z;

/**
 * An ordinary generating function whose requested coefficients must be integers.
 * @author Gregory Morse
 */
public class IntegerGfSequence extends GfSequence {

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param gf ordinary generating function
   */
  public IntegerGfSequence(final int offset, final String gf) {
    super(offset, gf);
  }

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param gf ordinary generating function
   */
  protected IntegerGfSequence(final int offset, final Series<Q> gf) {
    super(offset, gf);
  }

  @Override
  public Z a(final long n) {
    final Q value = q(n);
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral coefficient at index " + n);
    }
    return value.num();
  }
}
