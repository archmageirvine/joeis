package irvine.oeis.a173;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A173519 Number of partitions of n*(n+1)/2 into parts not greater than n.
 * @author Gregory Morse
 */
public class A173519 extends Sequence0 {

  private final IntUnaryOperator mWeight;
  private final List<Z[]> mTails = new ArrayList<>();
  private final List<Z> mCounts = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  protected A173519(final IntUnaryOperator weight) {
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A173519() {
    this(n -> Math.toIntExact((long) n * (n + 1) / 2));
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Extend the current product. For factor k only its last k coefficients
    // are needed to continue p(t,k) = p(t,k-1) + p(t-k,k).
    final int weight = mWeight.applyAsInt(mN);
    final Z[] block = new Z[weight + 1 - mCounts.size()];
    Arrays.fill(block, Z.ZERO);
    for (int k = 1; k < mN; ++k) {
      final Z[] tail = mTails.get(k - 1);
      int i = mCounts.size() % k;
      for (int j = 0; j < block.length; ++j) {
        block[j] = block[j].add(tail[i]);
        tail[i] = block[j];
        if (++i == k) {
          i = 0;
        }
      }
    }
    mCounts.addAll(Arrays.asList(block));
    // Include the new part size and save its tail for subsequent extensions.
    for (int t = mN; t <= weight; ++t) {
      mCounts.set(t, mCounts.get(t).add(mCounts.get(t - mN)));
    }
    final Z[] tail = new Z[mN];
    for (int t = weight - mN + 1; t <= weight; ++t) {
      tail[t % mN] = mCounts.get(t);
    }
    mTails.add(tail);
    return mCounts.get(weight);
  }
}
