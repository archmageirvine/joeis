package irvine.oeis.base;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Statistics of the distinct positive values of binary subsequences.
 * @author Gregory Morse
 */
public class BinarySubsequences extends AbstractSequence {

  private final Function<Set<Z>, Z> mStatistic;
  private Z mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param statistic function of the distinct positive values
   */
  protected BinarySubsequences(final int offset, final Function<Set<Z>, Z> statistic) {
    super(offset);
    mStatistic = statistic;
    mN = Z.valueOf(offset);
  }

  @Override
  public Z next() {
    final Set<Z> values = new HashSet<>();
    values.add(Z.ZERO);
    for (int k = mN.bitLength() - 1; k >= 0; --k) {
      final int bit = mN.testBit(k) ? 1 : 0;
      for (final Z v : new HashSet<>(values)) {
        values.add(v.multiply2().add(bit));
      }
    }
    mN = mN.add(1);
    values.remove(Z.ZERO);
    return mStatistic.apply(values);
  }
}
