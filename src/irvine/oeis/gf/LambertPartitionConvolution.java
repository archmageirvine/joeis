package irvine.oeis.gf;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;

/**
 * Convolutions of partition sequences with alternating Lambert series.
 * @author Gregory Morse
 */
public class LambertPartitionConvolution extends ConvolutionSequence {

  /** Choice of terms in the Lambert series. */
  protected enum Kind {
    MULTIPLES, ODD, ONE_DUPLICATE
  }

  /**
   * Choose the partition product and the Lambert sum.
   * @param partition coefficients of the partition product
   * @param kind terms in the Lambert sum
   * @param step step size for MULTIPLES
   */
  protected LambertPartitionConvolution(final Sequence partition, final Kind kind, final int step) {
    super(0, new LambdaSequence(n -> coefficient(n, kind, step)), partition);
  }

  private static Z alternatingDivisors(final long n) {
    final int twos = Long.numberOfTrailingZeros(n);
    return Functions.SIGMA0.z(n >> twos).multiply(1 - twos);
  }

  private static Z coefficient(final long n, final Kind kind, final int step) {
    if (n == 0) {
      return Z.ZERO;
    }
    switch (kind) {
      case ODD:
        final Z d = Functions.SIGMA0.z(n >> Long.numberOfTrailingZeros(n));
        return (n & 1) == 1 ? d : d.negate();
      case ONE_DUPLICATE:
        return Z.ONE.subtract(alternatingDivisors(n));
      default:
        return n % step == 0 ? alternatingDivisors(n / step) : Z.ZERO;
    }
  }
}
