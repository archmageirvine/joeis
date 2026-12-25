package irvine.oeis.a110;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a006.A006318;
import irvine.oeis.triangle.Triangle;

/**
 * A110107 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) is the number of Delannoy paths of length n, having k return steps to the line y = x from the line y = x+1 or from the line y = x-1 (i.e., E steps from the line y = x+1 to the line y = x or N steps from the line y = x-1 to the line y = x).
 * @author Gregory Morse
 */
public class A110107 extends Triangle {

  private final A006318 mSchroeder = new A006318();
  private final List<Z> mExcursions = new ArrayList<>();

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    // A diagonal step preserves the return count; an excursion adds one.
    while (mExcursions.size() <= n - k) {
      mExcursions.add(mSchroeder.next().multiply2());
    }
    Z result = get(n - 1, k);
    for (int j = 0; j <= n - k; ++j) {
      result = result.add(mExcursions.get(j).multiply(get(n - 1 - j, k - 1)));
    }
    return result;
  }
}
