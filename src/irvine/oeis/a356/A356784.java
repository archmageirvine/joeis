package irvine.oeis.a356;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A356784 Inventory of positions as an irregular table; row 0 contains 0, subsequent rows contain the 0-based positions of 0's, followed by the position of 1's, of 2's, etc. in prior rows flattened.
 * @author Gregory Morse
 */
public class A356784 extends AbstractSequence {

  private final List<Integer> mTerms = new ArrayList<>();
  private int mN = 0;
  private int mStage = 0;

  protected A356784(final int offset, final int... seed) {
    super(offset);
    for (final int t : seed) {
      mTerms.add(t);
    }
  }

  /** Construct the sequence. */
  public A356784() {
    this(0, 0);
  }

  protected int firstIndex(final int size) {
    return 0;
  }

  protected int limit(final int stage) {
    return Integer.MAX_VALUE;
  }

  protected void append(final List<Integer> terms, final int value, final List<Integer> positions) {
    terms.addAll(positions);
  }

  @Override
  public Z next() {
    if (mN == mTerms.size()) {
      final int max = limit(++mStage);
      final Map<Integer, List<Integer>> pos = new TreeMap<>();
      for (int k = firstIndex(mN); k < mN; ++k) {
        final int t = mTerms.get(k);
        if (t <= max) {
          pos.computeIfAbsent(t, key -> new ArrayList<>()).add(k + getOffset());
        }
      }
      pos.forEach((v, indexes) -> append(mTerms, v, indexes));
    }
    return Z.valueOf(mTerms.get(mN++));
  }
}
