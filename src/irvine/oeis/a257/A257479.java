package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A257479 Maximum kissing number in n dimensions: maximum number of unit spheres that can touch another unit sphere.
 * @author Georg Fischer
 */
public class A257479 extends LambdaSequence {

  /** Construct the sequence. */
  public A257479() {
    this(false);
  }

  // The A_n and D_n roots give sharp configurations through dimension 4 (Musin, arXiv:math/0309430).
  private static long roots(final long n) {
    return Math.max(n * (n + 1), 2 * n * (n - 1));
  }

  /**
   * Construct the kissing number sequence.
   * @param oneSided restrict centers to a closed hemisphere
   */
  protected A257479(final boolean oneSided) {
    super(1, n -> {
      if (n < 1 || n > 4) {
        throw new UnsupportedOperationException("Only dimensions 1 through 4 supported");
      }
      // A_n contains an equatorial A_(n-1), and D_4 contains D_3.
      // The remaining roots occur in opposite pairs (Musin, arXiv:math/0511071).
      return Z.valueOf(oneSided ? (roots(n) + roots(n - 1)) / 2 : roots(n));
    });
  }
}
