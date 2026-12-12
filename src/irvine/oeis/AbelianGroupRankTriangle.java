package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Rows counting finite abelian groups of a given order by their rank.
 * @author Gregory Morse
 */
public class AbelianGroupRankTriangle extends AbstractSequence {

  private final HashMap<Integer, Z[]> mPartitions = new HashMap<>();
  private final Sequence mOrders;
  private Z[] mRow = {};
  private int mPosition = 0;

  /**
   * Construct the sequence.
   * @param orders sequence of group orders at least two
   */
  protected AbelianGroupRankTriangle(final Sequence orders) {
    super(2);
    mOrders = orders;
  }

  private static Z[] cumulative(final int n) {
    // Conjugating partitions exchanges length and largest part.
    final Z[] counts = new Z[n + 1];
    final Z[] p = new Z[n + 1];
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    counts[0] = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      for (int j = k; j <= n; ++j) {
        p[j] = p[j].add(p[j - k]);
      }
      counts[k] = p[n];
    }
    return counts;
  }

  /**
   * Compute the rank histogram.
   * @param n order of the group
   * @return counts from rank one through the maximum rank
   */
  protected final Z[] row(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    int max = 0;
    for (final Z p : primes) {
      max = Math.max(max, fs.getExponent(p));
    }
    final Z[] counts = new Z[max];
    Z previous = Z.ZERO;
    for (int k = 1; k <= max; ++k) {
      Z product = Z.ONE;
      for (final Z p : primes) {
        final int e = fs.getExponent(p);
        product = product.multiply(mPartitions.computeIfAbsent(e, AbelianGroupRankTriangle::cumulative)[Math.min(k, e)]);
      }
      counts[k - 1] = product.subtract(previous);
      previous = product;
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mPosition == mRow.length) {
      mRow = row(mOrders.next());
      mPosition = 0;
    }
    return mRow[mPosition++];
  }
}
