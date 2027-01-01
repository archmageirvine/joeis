package irvine.oeis.a235;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A235684 Number of compositions of n into powers of 3 and doubled powers of 3.
 * @author Gregory Morse
 */
public class A235684 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (long k = 1; k <= n; k *= 3) {
      sum = sum.add(mTerms.get(n - (int) k));
      if (2 * k <= n) {
        sum = sum.add(mTerms.get(n - (int) (2 * k)));
      }
    }
    mTerms.add(sum);
    return sum;
  }
}
