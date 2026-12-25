package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * First standard composition with a given product or least common multiple.
 * @author Gregory Morse
 */
public class CompositionArithmeticInverse extends Sequence1 {

  private final boolean mLcm;
  private Z mN = Z.ZERO;

  /**
   * Choose the arithmetic statistic.
   * @param lcm true for least common multiple, false for product
   */
  protected CompositionArithmeticInverse(final boolean lcm) {
    mLcm = lcm;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.isOne()) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(mN);
    final List<Z> parts = new ArrayList<>();
    for (final Z p : fs.toZArray()) {
      int e = fs.getExponent(p);
      if (mLcm) {
        // Splitting coprime prime powers minimizes the sum of the parts.
        parts.add(p.pow(e));
      } else {
        // Splitting composite factors lowers the sum except at 2*2=2+2.
        // Four precedes the pair (2,2) in the order at equal weight.
        if (Z.TWO.equals(p)) {
          for (; e >= 2; e -= 2) {
            parts.add(Z.FOUR);
          }
        }
        for (int j = 0; j < e; ++j) {
          parts.add(p);
        }
      }
    }
    parts.sort(Collections.reverseOrder());
    Z code = Z.ZERO;
    for (final Z part : parts) {
      code = code.multiply2().add(1).shiftLeft(part.subtract(1).longValueExact());
    }
    return code;
  }
}
