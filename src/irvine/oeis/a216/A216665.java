package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A216665 Triangular array read by rows: T(n,k) is the number of partitions of n into k parts of 2 different sizes; n&gt;=3, 2&lt;=k&lt;=n-1.
 * @author Gregory Morse
 */
public class A216665 extends LambdaTable {

  /** Construct the sequence. */
  public A216665() {
    this(false);
  }

  /**
   * Construct the triangle.
   * @param coprime require relatively prime sizes
   */
  protected A216665(final boolean coprime) {
    super(3, 3, n -> new Integer[] {2, n - 1}, (n, k) -> count(n, k, coprime));
  }

  private static Z count(final int n, final int k, final boolean coprime) {
    long count = 0;
    for (int s = 1; s <= (n - 1) / k; ++s) {
      // The larger size occurs j times and exceeds s by (n-k*s)/j.
      final int rest = n - k * s;
      for (int j = 1; j < k && j <= rest; ++j) {
        if (rest % j == 0 && (!coprime || Functions.GCD.i(s, rest / j) == 1)) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
