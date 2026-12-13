package irvine.oeis.a259;

import irvine.math.MemoryFunction3;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A259356 Triangle T(n,k) read by rows: T(n,k) is the number of closed lambda-terms of size n with size 0 for the variables and k abstractions.
 * @author Gregory Morse
 */
public class A259356 extends LambdaTriangle {

  private static final class Counts extends MemoryFunction3<Integer, Z> {
    @Override
    protected Z compute(final Integer size, final Integer abstractions, final Integer binders) {
      if (abstractions < 0 || abstractions > size) {
        return Z.ZERO;
      }
      if (size == 0) {
        return Z.valueOf(binders);
      }
      Z sum = get(size - 1, abstractions - 1, binders + 1);
      for (int i = 0; i < size; ++i) {
        for (int j = Math.max(0, abstractions - (size - 1 - i)); j <= Math.min(i, abstractions); ++j) {
          sum = sum.add(get(i, j, binders).multiply(get(size - 1 - i, abstractions - j, binders)));
        }
      }
      return sum;
    }
  }

  private A259356(final Counts counts) {
    super(0, (n, k) -> counts.get(n, k, 0));
  }

  /** Construct the sequence. */
  public A259356() {
    this(new Counts());
  }
}
