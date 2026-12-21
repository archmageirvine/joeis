package irvine.oeis.a309;

import irvine.math.MemoryFunctionInt4;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A309931 Triangle read by rows: T(n,k) is the number of compositions of n with k parts and circular differences all equal to 1, 0, or -1.
 * @author Gregory Morse
 */
public class A309931 extends BaseTriangle {

  private final boolean mCircular;
  private final boolean mLevel;

  private final MemoryFunctionInt4<Z> mPaths = new MemoryFunctionInt4<>() {
    @Override
    protected Z compute(final int weight, final int length, final int last, final int first) {
      if (length == 0) {
        final int gap = Math.abs(last - first);
        return weight == 0 && (first == 0 || gap == 1 || (mLevel && gap == 0)) ? Z.ONE : Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int part = Math.max(1, last - 1); part <= last + 1; ++part) {
        if (part != last || mLevel) {
          sum = sum.add(paths(weight - part, length - 1, part, first));
        }
      }
      return sum;
    }
  };

  private Z paths(final int weight, final int length, final int last, final int first) {
    // Extremal suffixes rise by one or descend to one as quickly as possible.
    final long down = Math.min(length, last - 1);
    if (weight < down * last - down * (down + 1) / 2 + length - down
      || weight > (long) length * last + (long) length * (length + 1) / 2) {
      return Z.ZERO;
    }
    return mPaths.get(weight, length, last, first);
  }

  /**
   * Construct the triangle.
   * @param offset first row
   * @param circular also constrain the closing step
   * @param level allow equal consecutive parts
   */
  protected A309931(final int offset, final boolean circular, final boolean level) {
    super(offset, offset, 1, n -> circular && !level ? n / 3 + 1 : n + 1);
    mCircular = circular;
    mLevel = level;
  }

  @Override
  public Z triangleElement(final int weight, final int k) {
    final int length = mCircular && !mLevel ? 2 * k : k;
    Z sum = Z.ZERO;
    for (int first = 1; first <= weight - length + 1; ++first) {
      sum = sum.add(paths(weight - first, length - 1, first, mCircular ? first : 0));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A309931() {
    this(1, true, true);
  }
}
