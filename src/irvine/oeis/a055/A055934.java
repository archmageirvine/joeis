package irvine.oeis.a055;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A055934 a(0) = 1; a(n) = sum of a(j)'s, j&lt;n, where n is divisible by a(j).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A055934 extends Sequence0 {

  private final Map<Z, Long> mCounts = new HashMap<>();
  private final BiFunction<Z, Z, Z> mWeight;
  private long mN = -1;

  /**
   * Construct a sequence by summing a weight over the preceding terms.
   * @param weight contribution of a previous term at the current index
   */
  protected A055934(final BiFunction<Z, Z, Z> weight) {
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A055934() {
    this((n, k) -> n.mod(k).isZero() ? k : Z.ZERO);
  }

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    Z sum = mN == 0 ? Z.ONE : Z.ZERO;
    for (final Map.Entry<Z, Long> e : mCounts.entrySet()) {
      sum = sum.add(mWeight.apply(n, e.getKey()).multiply(e.getValue()));
    }
    mCounts.merge(sum, 1L, Long::sum);
    return sum;
  }
}
