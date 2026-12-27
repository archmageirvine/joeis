package irvine.oeis.a161;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A161407 Number of partitions of n^2 into parts smaller than n.
 * @author Gregory Morse
 */
public class A161407 extends AbstractSequence {

  private final IntUnaryOperator mWeight;
  private final IntUnaryOperator mBound;
  private Z[] mCounts = new Z[0];
  private int mN;

  protected A161407(final int offset, final IntUnaryOperator weight, final IntUnaryOperator bound) {
    super(offset);
    mWeight = weight;
    mBound = bound;
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A161407() {
    this(0, n -> Math.multiplyExact(n, n), n -> n - 1);
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      // Read the required coefficients as each allowed part enters the product.
      final int end = mN + Math.max(8, mN / 4);
      final Z[] counts = new Z[end + 1];
      final Z[] p = new Z[mWeight.applyAsInt(end) + 1];
      Arrays.fill(p, Z.ZERO);
      p[0] = Z.ONE;
      int part = 0;
      for (int n = mN; n <= end; ++n) {
        while (part < mBound.applyAsInt(n)) {
          ++part;
          for (int k = part; k < p.length; ++k) {
            p[k] = p[k].add(p[k - part]);
          }
        }
        counts[n] = p[mWeight.applyAsInt(n)];
      }
      mCounts = counts;
    }
    return mCounts[mN];
  }
}
