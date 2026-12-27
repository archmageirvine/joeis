package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A270000 Harmonic fractility of n.
 * @author Gregory Morse
 */
public class A270000 extends Sequence2 {

  private int mN = 1;

  @Override
  public Z next() {
    final int n = ++mN;
    final int[] seen = new int[n + 1];
    int cycles = 0;
    for (int k = 1; k <= n; ++k) {
      int x = k;
      while (seen[x] == 0) {
        seen[x] = k;
        // For x/n, the rescaled subinterval coordinate has numerator q*(x - n%x).
        x = (n / x) * (x - n % x);
      }
      if (seen[x] == k) {
        ++cycles;
      }
    }
    return Z.valueOf(cycles);
  }
}
