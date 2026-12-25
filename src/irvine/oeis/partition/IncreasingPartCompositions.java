package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * Compositions with sizes supplied in increasing order.
 * @author Gregory Morse
 */
public class IncreasingPartCompositions extends MemorySequence {
  private final Sequence mSource;
  private final List<Integer> mParts = new ArrayList<>();
  private Z mPart;

  /**
   * Choose the allowed part sizes.
   * @param sizes increasing positive part sizes
   */
  public IncreasingPartCompositions(final Sequence sizes) {
    mSource = sizes;
    mPart = sizes.next();
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    if (n == 0) {
      return Z.ONE;
    }
    while (mPart != null && mPart.compareTo(n) <= 0) {
      mParts.add(mPart.intValueExact());
      mPart = mSource.next();
    }
    Z total = Z.ZERO;
    for (final int part : mParts) {
      total = total.add(a(n - part));
    }
    return total;
  }
}
