package irvine.oeis.a342;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A342154 Number of partitions of n^5 into two positive squares.
 * @author Gregory Morse
 */
public class A342154 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // Count signed ordered representations of n^5 divided by four.
    final FactorSequence fs = Jaguar.factor(mN);
    Z count = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (p.mod(4) == 1) {
        count = count.multiply(5L * e + 1);
      } else if (p.mod(4) == 3 && (e & 1) != 0) {
        return Z.ZERO;
      }
    }
    // Remove the axes and compensate for the diagonal before halving.
    return count.subtract(Z.valueOf(mN).isSquare() ? 1 : 0).add((mN & 1) == 0 && Z.valueOf(mN / 2).isSquare() ? 1 : 0).divide2();
  }
}
