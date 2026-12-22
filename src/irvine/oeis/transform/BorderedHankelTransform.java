package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Hankel determinants using bordered fraction-free elimination.
 * @author Gregory Morse
 */
public class BorderedHankelTransform extends AbstractSequence {
  private final Sequence mSource;
  private final List<Z> mMoments = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();
  private int mOrder;
  private boolean mEmpty;
  private boolean mPivoting;

  /**
   * Construct the transform from successive moments.
   * @param offset first sequence index
   * @param source moment stream, starting at its first required moment
   * @param empty include the determinant of order zero
   */
  protected BorderedHankelTransform(final int offset, final Sequence source, final boolean empty) {
    super(offset);
    mSource = source;
    mEmpty = empty;
  }

  private Z pivotedDeterminant() {
    final DefaultMatrix<Q> matrix = new DefaultMatrix<>(mOrder, mOrder, Q.ZERO);
    for (int i = 0; i < mOrder; ++i) {
      for (int j = 0; j < mOrder; ++j) {
        matrix.set(i, j, new Q(mMoments.get(i + j)));
      }
    }
    return new MatrixField<>(mOrder, Rationals.SINGLETON).det(matrix).toZ();
  }

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return Z.ONE;
    }
    final int last = mOrder++;
    while (mMoments.size() <= 2 * last) {
      mMoments.add(mSource.next());
    }
    if (mPivoting) {
      return pivotedDeterminant();
    }
    final Z[] border = new Z[mOrder];
    for (int j = 0; j <= last; ++j) {
      border[j] = mMoments.get(last + j);
    }
    Z previous = Z.ONE;
    for (int k = 0; k < last; ++k) {
      final Z pivot = mRows.get(k)[k];
      final Z factor = border[k];
      // Earlier rows store their couplings before each completed elimination step.
      for (int j = k + 1; j <= last; ++j) {
        final Z other = j == last ? factor : mRows.get(j)[k];
        border[j] = border[j].multiply(pivot).subtract(factor.multiply(other)).divide(previous);
      }
      previous = pivot;
    }
    if (border[last].isZero()) {
      // A zero leading principal minor invalidates unpivoted bordering, not the definition.
      mPivoting = true;
      mRows.clear();
    } else {
      mRows.add(border);
    }
    return border[last];
  }
}
