package irvine.oeis.a336;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A336419 Number of divisors d of the n-th superprimorial A006939(n) with distinct prime exponents such that the quotient A006939(n)/d also has distinct prime exponents.
 * @author Gregory Morse
 */
public class A336419 extends Sequence0 {

  private int mN = -1;

  private boolean mBuilding = false;
  private static final int SPLIT = 15;
  private final Map<Integer, Integer> mPrefixes = new HashMap<>();

  // Mirror the left mask so the two forbidden sets line up for x + y = k.
  // Exponent zero on either side is always available.
  private long count(final int k, final int left, final int right) {
    final int end = 1 << k;
    int choices = (2 * end - 1) & ~(left | right);
    if (k == mN) {
      return Integer.bitCount(choices);
    }
    if (k == SPLIT && mBuilding) {
      // Below the split both masks fit in 16 bits. Store the number of
      // prefixes giving each pair, rather than revisiting them for every n.
      mPrefixes.merge((left << 16) | right, 1, Integer::sum);
      return 0;
    }
    long sum = 0;
    while (choices != 0) {
      final int bit = Integer.lowestOneBit(choices);
      choices ^= bit;
      sum += count(k + 1, (left | (bit & ~end)) << 1, right | (bit & ~1));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // By symmetry we can put the first prime on the right.
    if (mN <= SPLIT) {
      return mN == 1 ? Z.TWO : Z.valueOf(2 * count(2, 0, 2));
    }
    // A suffix has at most (n+1)! / 15! choices, which fits a long up to n=27.
    if (mN <= 27) {
      if (mPrefixes.isEmpty()) {
        mBuilding = true;
        count(2, 0, 2);
        mBuilding = false;
      }
      Z sum = Z.ZERO;
      for (final Map.Entry<Integer, Integer> e : mPrefixes.entrySet()) {
        final int masks = e.getKey();
        sum = sum.add(Z.valueOf(count(SPLIT, masks >>> 16, masks & 0xFFFF)).multiply(e.getValue()));
      }
      return sum.multiply2();
    }
    return Arrays.stream(new A336870().row(mN)).reduce(Z.ZERO, Z::add);
  }
}
