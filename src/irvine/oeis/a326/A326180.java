package irvine.oeis.a326;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326180 Number of maximal subsets of {1..n} containing n whose product is divisible by their sum.
 * @author Gregory Morse
 */
public class A326180 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // Descending masks visit every strict superset before its subsets.
    final List<Z> maximal = new ArrayList<>();
    final Z top = Z.ONE.shiftLeft(mN - 1);
    for (Z mask = top.multiply2().subtract(1); mask.compareTo(top) >= 0; mask = mask.subtract(1)) {
      if (!covered(maximal, mask)) {
        Z product = Z.ONE;
        long sum = 0;
        Z bits = mask;
        while (!bits.isZero()) {
          final int k = bits.getLowestSetBit();
          product = product.multiply(k + 1);
          sum += k + 1;
          bits = bits.clearBit(k);
        }
        if (product.mod(sum) == 0) {
          maximal.add(mask);
        }
      }
    }
    return Z.valueOf(maximal.size());
  }

  private boolean covered(final List<Z> maximal, final Z mask) {
    for (final Z m : maximal) {
      if (mask.andNot(m).isZero()) {
        return true;
      }
    }
    return false;
  }
}
