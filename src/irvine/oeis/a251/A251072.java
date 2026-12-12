package irvine.oeis.a251;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.StraightBarStripSequence;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A251072 Number A(n,k) of tilings of a 3k X n rectangle using 3n k-ominoes of shape I; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A251072 extends UpperLeftTriangle {

  private final Map<Integer, MemorySequence> mCounts = new HashMap<>();

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k <= 1 || n < k) {
      return Z.ONE;
    }
    if (n == k) {
      // Horizontal rows span the full width; the other rows occur
      // in blocks of k, tiled uniquely by vertical pieces.
      return Binomial.binomial(k + 2L, 2).add(2L * k + 3);
    }
    if (n < 2L * k) {
      // Coefficient of z^3 in 1/(1-z-p*z/(1-z)^(k-1)),
      // Theorem 2.8 of arXiv:2206.04437, with the sides exchanged.
      final Z p = Z.valueOf(n - k + 1);
      final Z q = p.add(1);
      return q.pow(3).add(p.multiply(q).multiply(2L * (k - 1))).add(p.multiply(Binomial.binomial(k, 2)));
    }
    return mCounts.computeIfAbsent(k, j -> MemorySequence.cache(0, new StraightBarStripSequence(3 * j, j))).a(n);
  }
}
