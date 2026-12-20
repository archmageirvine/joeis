package irvine.oeis.a005;

import java.util.ArrayList;
import java.util.List;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A005984 Related to recurrences over rings.
 * @author Sean A. Irvine
 */
public class A005984 extends Sequence1 {

  // After Michel Marcus
  private final List<Integer> mOrder = new ArrayList<>();

  {
    mOrder.add(0);
  }

  @Override
  public Z next() {
    final int limit = Math.multiplyExact(mOrder.size(), 2);
    for (int n = mOrder.size(); n < limit; ++n) {
      // The order at x+1 of an lcm is the maximum of the orders.
      int max = 0;
      for (int bits = n; bits != 0; bits &= bits - 1) {
        max = Math.max(max, mOrder.get(n - Integer.lowestOneBit(bits)));
      }
      final Z q = BinaryPolynomial.substituteXPlusOne(Z.valueOf(2L * n + 1));
      mOrder.add(max + q.and(q.negate()).bitLength() - 1);
    }
    return Z.valueOf(mOrder.get(limit - 1));
  }
}
