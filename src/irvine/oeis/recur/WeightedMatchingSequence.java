package irvine.oeis.recur;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Weighted perfect matchings on 2n vertices, or equivalently the hafnian.
 * @author Gregory Morse
 */
public abstract class WeightedMatchingSequence extends AbstractSequence {

  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   */
  protected WeightedMatchingSequence(final int offset) {
    super(offset);
    mN = offset - 1;
  }

  /**
   * Return the weight of an edge, with the smaller endpoint first.
   * @param size number of vertices
   * @param i first endpoint, starting at 1
   * @param j second endpoint, starting at 1
   * @return edge weight
   */
  protected abstract Z weight(int size, int i, int j);

  private Z count(final Z[][] weights, final BigInteger unused, final Map<BigInteger, Z> cache) {
    if (unused.signum() == 0) {
      return Z.ONE;
    }
    final Z known = cache.get(unused);
    if (known != null) {
      return known;
    }
    final int i = unused.getLowestSetBit();
    final BigInteger rest = unused.clearBit(i);
    Z total = Z.ZERO;
    for (BigInteger partners = rest; partners.signum() != 0; ) {
      final int j = partners.getLowestSetBit();
      final Z w = weights[i][j];
      if (w.signum() != 0) {
        total = total.add(w.multiply(count(weights, rest.clearBit(j), cache)));
      }
      partners = partners.clearBit(j);
    }
    cache.put(unused, total);
    return total;
  }

  @Override
  public Z next() {
    final int size = 2 * ++mN;
    final Z[][] weights = new Z[size][size];
    for (int i = 0; i < size; ++i) {
      for (int j = i + 1; j < size; ++j) {
        weights[i][j] = weight(size, i + 1, j + 1);
      }
    }
    return count(weights, BigInteger.ONE.shiftLeft(size).subtract(BigInteger.ONE), new HashMap<>());
  }
}
