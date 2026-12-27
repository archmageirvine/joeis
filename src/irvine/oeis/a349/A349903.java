package irvine.oeis.a349;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InverseEulerTransform;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A349903 Array read by ascending antidiagonals. Inverse Euler transform of the right-shifted k-bonacci numbers.
 * @author Gregory Morse
 */
public class A349903 extends UpperLeftTriangle {

  private final MemoryFunctionInt2<Z> mF = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k <= 1) {
        return k == 1 ? Z.ONE : Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= Math.min(n, k); ++j) {
        sum = sum.add(get(n, k - j));
      }
      return sum;
    }
  };

  /** Construct the sequence. */
  public A349903() {
    super(0, 0, 1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return new InverseEulerTransform(new LambdaSequence(0, j -> mF.get(n, j.intValue() - Math.max(0, n - 2)))).skip(k).next();
  }
}
