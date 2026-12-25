package irvine.oeis.recur;

import java.util.function.IntToLongFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Weighted perfect matchings with weight L(i) + R(j) for i &lt; j.
 * The two state indices count open left endpoints, grouped by the
 * endpoint chosen to supply the weight of the edge.
 * @author Gregory Morse
 */
public class SeparableHafnianSequence extends Sequence0 {

  private final IntToLongFunction mLeft;
  private final IntToLongFunction mRight;
  private Z[][] mCounts = {{Z.ONE}};
  private int mSize = -2;

  /**
   * Construct the sequence.
   * @param left contribution from the smaller endpoint
   * @param right contribution from the larger endpoint
   */
  protected SeparableHafnianSequence(final IntToLongFunction left, final IntToLongFunction right) {
    mLeft = left;
    mRight = right;
  }

  private static void add(final Z[][] counts, final int l, final int r, final Z value) {
    if (!value.isZero()) {
      final Z previous = counts[l][r];
      counts[l][r] = previous == null ? value : previous.add(value);
    }
  }

  private void append(final int i) {
    final long left = mLeft.applyAsLong(i);
    final long right = mRight.applyAsLong(i);
    final Z[][] next = new Z[i + 1][i + 1];
    for (int l = 0; l < i; ++l) {
      for (int r = (i - 1 - l) & 1; r < i - l; r += 2) {
        final Z value = mCounts[l][r];
        if (value != null && !value.isZero()) {
          add(next, l + 1, r, value.multiply(left));
          add(next, l, r + 1, value);
          if (l > 0) {
            add(next, l - 1, r, value.multiply(l));
          }
          if (r > 0) {
            add(next, l, r - 1, value.multiply(r * right));
          }
        }
      }
    }
    mCounts = next;
  }

  @Override
  public Z next() {
    mSize += 2;
    if (mSize > 0) {
      append(mSize - 1);
      append(mSize);
    }
    return mCounts[0][0] == null ? Z.ZERO : mCounts[0][0];
  }
}
