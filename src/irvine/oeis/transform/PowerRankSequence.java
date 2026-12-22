package irvine.oeis.transform;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Ranks in joint orderings of powers.
 * @author Gregory Morse
 */
public class PowerRankSequence extends LambdaSequence {

  /**
   * Ranks obtained from n plus the integer part of a power.
   * @param offset first sequence index
   * @param shift adjustment from the sequence index to the power base
   * @param adjustment constant added to the rank
   * @param power algebraic irrational exponent
   */
  protected PowerRankSequence(final int offset, final int shift, final int adjustment, final CR power) {
    super(offset, n -> Z.valueOf(n).add(adjustment).add(powerFloor(Z.valueOf(n).add(shift), power)));
  }

  /**
   * Ranks of the powers of one base among powers of three independent bases.
   * @param offset first sequence index
   * @param shift adjustment from the sequence index to the exponent
   * @param adjustment constant added to the rank
   * @param base base whose powers are ranked
   * @param other another base
   * @param third the third base
   */
  protected PowerRankSequence(final int offset, final int shift, final int adjustment, final int base,
                              final int other, final int third) {
    super(offset, n -> {
      final Z value = Z.valueOf(base).pow(Z.valueOf(n).add(shift));
      return Z.valueOf(n).add(adjustment).add(Functions.FLOOR_LOG.i(value, Z.valueOf(other)))
        .add(Functions.FLOOR_LOG.i(value, Z.valueOf(third)));
    });
  }

  private static Z powerFloor(final Z base, final CR power) {
    if (base.isOne()) {
      return Z.ONE;
    }
    // For integral base > 1, Gelfond-Schneider excludes an integer value.
    final CR value = CR.valueOf(base).pow(power);
    for (int bits = 32; ; bits += 32) {
      final Z dyadic = value.getApprox(-bits);
      // The integer approximation has error strictly less than one unit.
      final Z lo = dyadic.subtract(1).shiftRight(bits);
      if (lo.equals(dyadic.add(1).shiftRight(bits))) {
        return lo;
      }
    }
  }
}
