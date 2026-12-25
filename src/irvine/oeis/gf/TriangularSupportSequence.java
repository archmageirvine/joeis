package irvine.oeis.gf;

import java.util.function.LongFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Coefficients supported at triangular indices.
 * @author Gregory Morse
 */
public class TriangularSupportSequence extends LambdaSequence {

  /**
   * Construct the series.
   * @param offset first sequence index
   * @param weight coefficient at the kth triangular index
   */
  public TriangularSupportSequence(final int offset, final LongFunction<Z> weight) {
    super(offset, n -> {
      final Z index = Z.valueOf(n);
      final long k = index.multiply(8).add(1).sqrt().divide2().longValueExact();
      return Functions.TRIANGULAR.z(k).equals(index) ? weight.apply(k) : Z.ZERO;
    });
  }

  /**
   * The parity of the kth triangular number.
   * @param k index
   * @return parity
   */
  public static long triangularParity(final long k) {
    return (k ^ (k >>> 1)) & 1;
  }

  /**
   * Geometric weights times the odd numbers.
   * @param k index
   * @param base geometric base
   * @param negateArgument whether to replace x by -x
   * @return the weight
   */
  public static Z weighted(final long k, final int base, final boolean negateArgument) {
    final Z weight = Z.valueOf(base).pow(k).multiply(2 * k + 1);
    return negateArgument && triangularParity(k) != 0 ? weight.negate() : weight;
  }

  /**
   * Quadratically weighted theta coefficients.
   * @param k index
   * @param base geometric base
   * @return the weight
   */
  public static Z quadraticWeight(final long k, final int base) {
    final Z b = Z.valueOf(base);
    final long exponent = k == 0 ? 0 : Functions.TRIANGULAR.l(k - 1);
    return b.pow(exponent).multiply(b.pow(2 * k + 1).add(1)).divide(base + 1);
  }

  /**
   * Geometrically scaled coefficients of (2*4^k+1)/3.
   * @param k index
   * @param base geometric base
   * @return the weight
   */
  public static Z scaled(final long k, final int base) {
    return Z.valueOf(base).pow(k).multiply(Z.ONE.shiftLeft(2 * k + 1).add(1).divide(3));
  }
}
