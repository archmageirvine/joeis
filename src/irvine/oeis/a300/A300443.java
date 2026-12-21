package irvine.oeis.a300;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A300443 Number of binary enriched p-trees of weight n.
 * @author Gregory Morse
 */
public class A300443 extends AbstractSequence {

  private final List<Z> mCounts = new ArrayList<>();

  /** Construct the sequence. */
  public A300443() {
    this(0);
  }

  /** Construct with the given offset. */
  protected A300443(final int offset) {
    super(offset);
    if (offset == 1) {
      mCounts.add(Z.ZERO);
    }
  }

  /** Contribution of a single leaf. */
  protected Z leaf(final int n) {
    return Z.ONE;
  }

  @Override
  public Z next() {
    final int n = mCounts.size();
    Z count = leaf(n);
    for (int k = 1; k <= n / 2; ++k) {
      count = count.add(mCounts.get(k).multiply(mCounts.get(n - k)));
    }
    mCounts.add(count);
    return count;
  }
}
