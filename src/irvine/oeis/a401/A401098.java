package irvine.oeis.a401;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A401098 Total number of (non-null) connected induced subgraphs in all connected labeled graphs on n vertices.
 * @author Gregory Morse
 */
public class A401098 extends A401097 {

  private final List<Z> mCounts = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mCounts.size() + 1;
    Z sum = super.next();
    // Remove graphs in which the component containing the marked set is proper.
    for (int k = 1; k < n; ++k) {
      sum = sum.subtract(Binomial.binomial(n, k).multiply(mCounts.get(k - 1)).shiftLeft((long) (n - k) * (n - k - 1) / 2));
    }
    mCounts.add(sum);
    return sum;
  }
}
