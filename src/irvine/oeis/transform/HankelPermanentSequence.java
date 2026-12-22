package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Permanents of leading Hankel matrices.
 * @author Gregory Morse
 */
public class HankelPermanentSequence extends Sequence0 {
  private final Sequence mSource;
  private final List<Z> mMoments = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the transform, including the empty matrix.
   * @param source stream of moments
   */
  protected HankelPermanentSequence(final Sequence source) {
    mSource = source;
  }

  /**
   * Evaluate a Hankel permanent from its moments.
   * @param order order of the matrix
   * @param moment moment function, indexed from zero
   * @return the permanent
   */
  public static Z permanent(final int order, final IntFunction<Z> moment) {
    if (order >= Long.SIZE - 1) {
      throw new UnsupportedOperationException("The permanent requires too many subsets");
    }
    if (order == 0) {
      return Z.ONE;
    }
    final Z[] entries = new Z[2 * order - 1];
    for (int k = 0; k < entries.length; ++k) {
      entries[k] = moment.apply(k);
    }
    final DefaultMatrix<Z> matrix = new DefaultMatrix<>(order, order, Z.ZERO);
    for (int i = 0; i < order; ++i) {
      for (int j = 0; j < order; ++j) {
        matrix.set(i, j, entries[i + j]);
      }
    }
    return new MatrixRing<>(order, Integers.SINGLETON).permanent(matrix);
  }

  @Override
  public Z next() {
    ++mN;
    while (mMoments.size() < 2 * mN - 1) {
      mMoments.add(mSource.next());
    }
    return permanent(mN, mMoments::get);
  }
}
