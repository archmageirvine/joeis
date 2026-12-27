package irvine.oeis.a319;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319329 Heinz numbers of integer partitions, whose length is equal to the GCD of the parts and whose sum is equal to the LCM of the parts, in increasing order.
 * @author Gregory Morse
 */
public class A319329 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mLimit = Z.ONE;

  // Divide each part by the length g. The last part must divide the preceding sum.
  private void search(final int g, final int left, final int min, final long sum, final int gcd, final Z lcm, final Z product, final Z lower) {
    for (int k = min; left > 1 || k <= sum; ++k) {
      final Z p = Functions.PRIME.z((long) g * k);
      if (product.multiply(p.pow(left)).compareTo(mLimit) > 0) {
        break;
      }
      if (left > 1) {
        search(g, left - 1, k, Math.addExact(sum, k), Functions.GCD.i(gcd, k), lcm.lcm(k), product.multiply(p), lower);
      } else if (sum % k == 0 && Functions.GCD.i(gcd, k) == 1 && lcm.lcm(k).equals(Z.valueOf(Math.addExact(sum, k)))) {
        final Z h = product.multiply(p);
        if (h.compareTo(lower) > 0) {
          mPending.add(h);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      final Z lower = mLimit;
      mLimit = mLimit.multiply(4);
      // The only singleton is (1).
      if (lower.isOne()) {
        mPending.add(Z.TWO);
      }
      for (int g = 2; Functions.PRIME.z(g).pow(g).compareTo(mLimit) <= 0; ++g) {
        search(g, g, 1, 0, 0, Z.ONE, Z.ONE, lower);
      }
    }
    return mPending.pollFirst();
  }
}
