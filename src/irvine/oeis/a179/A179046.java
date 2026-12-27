package irvine.oeis.a179;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A179046 Partitions into distinct parts with minimal difference 3 and minimal part &gt;= 3.
 * @author Gregory Morse
 */
public class A179046 extends Sequence0 {

  private final IntUnaryOperator mIncrement;
  private final IntUnaryOperator mWeight;
  private int mN = -1;
  private Z[] mCounts = new Z[0];

  protected A179046(final IntUnaryOperator increment, final IntUnaryOperator weight) {
    mIncrement = increment;
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A179046() {
    this(k -> 3 * k, k -> k);
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN + 16;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      mCounts[0] = Z.ONE;
      final Z[] p = mCounts.clone();
      // Remove the minimal staircase and distribute the remaining slack.
      int shift = 0;
      for (int k = 1; shift < size; ++k) {
        shift += mIncrement.applyAsInt(k);
        final int part = mWeight.applyAsInt(k);
        for (int j = 0; j < size - shift; ++j) {
          if (j >= part) {
            p[j] = p[j].add(p[j - part]);
          }
          mCounts[j + shift] = mCounts[j + shift].add(p[j]);
        }
      }
    }
    return mCounts[mN];
  }
}
