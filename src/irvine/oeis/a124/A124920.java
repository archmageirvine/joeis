package irvine.oeis.a124;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A124920 Location of record values in A080577; also partial sums of A006128 plus 1.
 * @author Gregory Morse
 */
public class A124920 extends Sequence1 {

  private final List<Z> mParts = new ArrayList<>();
  private Z mSum = Z.ONE;

  @Override
  public Z next() {
    // Multiplying the g.f. for total parts by Euler's product leaves
    // the Lambert series for the divisor count.
    final int n = mParts.size();
    Z t = n == 0 ? Z.ZERO : Functions.SIGMA0.z(n);
    for (int k = 1; k * (3L * k - 1) <= 2L * n; ++k) {
      final int j = n - (int) (k * (3L * k - 1) / 2);
      final Z pair = j < k ? mParts.get(j) : mParts.get(j).add(mParts.get(j - k));
      t = (k & 1) == 1 ? t.add(pair) : t.subtract(pair);
    }
    mParts.add(t);
    mSum = mSum.add(t);
    return mSum;
  }
}
