package irvine.oeis.a316;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.EulerTransform;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A316101 Sequence a_k of column k shifts left when Weigh transform is applied k times with a_k(n) = n for n&lt;2; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A316101 extends UpperLeftTriangle {

  private final List<MemorySequence> mColumns = new ArrayList<>();

  /** Construct the sequence. */
  public A316101() {
    super(0, 0, -1);
  }

  private static Sequence weigh(final Sequence source) {
    // 1 + x^j = (1 - x^(2j)) / (1 - x^j).
    final List<Z> terms = new ArrayList<>();
    return new EulerTransform(new LambdaSequence(1, n -> {
      final Z t = source.next();
      terms.add(t);
      return (n & 1) == 1 ? t : t.subtract(terms.get(n.intValue() / 2 - 1));
    }));
  }

  private static MemorySequence column(final int k) {
    return MemorySequence.cachedSequence(new Sequence0() {
      private int mN = -1;
      private Z mLast = Z.ONE;
      private Sequence mTransform = new LambdaSequence(1, n -> mLast);
      {
        for (int j = 0; j < k; ++j) {
          mTransform = weigh(mTransform);
        }
      }

      @Override
      public Z next() {
        if (++mN > 1) {
          mLast = mTransform.next();
        }
        return mN == 0 ? Z.ZERO : mLast;
      }
    });
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    while (mColumns.size() <= k) {
      mColumns.add(column(mColumns.size()));
    }
    return mColumns.get(k).a(n);
  }
}
