package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000262;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.Triangle;

/**
 * A216294 Triangular array read by rows: T(n,k) is the number of partial permutations of {1,2,...,n} that have exactly k cycles, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A216294 extends Triangle {

  private final MemorySequence mLists = MemorySequence.cachedSequence(new A000262());

  @Override
  public Z compute(final int n, final int k) {
    Z total = Z.ZERO;
    // Choose the vertices on cycles, and partition the others into directed paths.
    for (int j = k; j <= n; ++j) {
      total = total.add(Binomial.binomial(n, j).multiply(Functions.STIRLING1.z(j, k).abs()).multiply(mLists.a(n - j)));
    }
    return total;
  }
}
