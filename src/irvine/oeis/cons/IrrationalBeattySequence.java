package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Beatty sequence with a certified floor for an irrational slope.
 * @author Gregory Morse
 */
public class IrrationalBeattySequence extends BeattySequence {

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param slope an irrational slope
   */
  public IrrationalBeattySequence(final int offset, final CR slope) {
    super(offset, slope);
  }

  @Override
  public Z a(final Z n) {
    if (n.isZero()) {
      return Z.ZERO;
    }
    final CR value = getCR().multiply(n);
    for (int bits = 16; ; bits = Math.multiplyExact(2, bits)) {
      // The exact scaled value lies strictly between approx-1 and approx+1.
      final Z approx = value.getApprox(-bits);
      final Z lower = approx.subtract(1);
      final Z[] division = lower.divideAndRemainder(Z.ONE.shiftLeft(bits));
      final Z floor = division[1].signum() < 0 ? division[0].subtract(1) : division[0];
      if (approx.add(1).compareTo(floor.add(1).shiftLeft(bits)) <= 0) {
        return floor;
      }
    }
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }
}
