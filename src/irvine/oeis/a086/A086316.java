package irvine.oeis.a086;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.a003.A003586;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A086316 Decimal expansion of estimate of the strongly triple-free set constant.
 * @author Gregory Morse
 */
public class A086316 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A086316() {
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // For each fixed part coprime to 6 the exponent pairs (i,j)
        // form a Ferrers diagram. Its larger checkerboard class is
        // optimal: peel rim dominoes to a staircase, then pair along
        // rows, leaving only cells of one color on its sloping edge.
        // Each increase in the maximum at v = 2^i 3^j contributes
        // density 1/(3v), since the coprime parts have density 1/3.
        final int bits = Math.max(0, -precision);
        final int m = bits + 6 + 2 * Z.valueOf(bits + 8).bitLength();
        final Z unit = Z.ONE.shiftLeft(m);
        final A003586 smooth = new A003586();
        final long[] counts = new long[2];
        Z sum = Z.ZERO;
        // Beyond 2^m each fixed j with 3^j <= 2^m contributes at
        // most 2^(1-m) before division by 3. Larger j add < 3*2^-m.
        for (Z v = smooth.next(); v.compareTo(unit) <= 0; v = smooth.next()) {
          final int i = v.getLowestSetBit();
          // Bit 1 of 3^j gives j mod 2.
          final int color = (i & 1) ^ (v.testBit(i + 1) ? 1 : 0);
          if (++counts[color] > counts[1 - color]) {
            sum = sum.add(unit.divide(v));
          }
        }
        return sum.divide(3).shiftRight(m + precision - 1).add(1).shiftRight(1);
      }
    });
  }
}
