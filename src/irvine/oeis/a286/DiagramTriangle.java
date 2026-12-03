package irvine.oeis.a286;

import java.util.function.BiFunction;
import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * Diagram-counting triangle with row lengths determined by the loop bound.
 * @author Gregory Morse
 */
abstract class DiagramTriangle extends BaseTriangle {
  private final BiFunction<Integer, Integer, Z> mEntries;

  DiagramTriangle(final Function<Integer, Integer> size, final BiFunction<Integer, Integer, Z> entries) {
    this(0, 0, size, entries);
  }

  DiagramTriangle(final int offset, final int rowShift, final Function<Integer, Integer> size, final BiFunction<Integer, Integer, Z> entries) {
    super(offset, rowShift, 0, n -> size.apply(n + rowShift));
    mEntries = entries;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return triangleElement(n + mRowShift, k);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n < mRowShift || k < 0 || k >= mSizeFct.apply(n - mRowShift) ? Z.ZERO : mEntries.apply(n, k);
  }

  @Override
  public Z get(final int n, final int k) {
    return compute(n, k);
  }
}
