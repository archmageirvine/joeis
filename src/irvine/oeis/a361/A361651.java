package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000111;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.Triangle;

/**
 * A361651 Number T(n,k) of permutations p of [n] such that p(i), p(i+k), p(i+2k),... form an up-down sequence for i in [k]; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A361651 extends Triangle {

  private final MemorySequence mEuler = MemorySequence.cachedSequence(new A000111());

  /**
   * Count independent alternating subsequences with common stride k.
   * @param n number of labels
   * @param k stride
   * @return count of suitable permutations
   */
  public Z count(final int n, final int k) {
    if (k >= n) {
      return Functions.FACTORIAL.z(n);
    }
    if (k == 0) {
      return Z.ZERO;
    }
    // Choose the labels of each residue class, and arrange each independently.
    final int q = n / k;
    final int r = n % k;
    final Z denominator = Functions.FACTORIAL.z(q).pow(k - r).multiply(Functions.FACTORIAL.z(q + 1).pow(r));
    return Functions.FACTORIAL.z(n).divide(denominator).multiply(mEuler.a(q).pow(k - r)).multiply(mEuler.a(q + 1).pow(r));
  }

  @Override
  protected Z compute(final int n, final int k) {
    return count(n, k);
  }
}
