package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A292159 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Re((k*i; x)_inf), and (a; q)_inf is the q-Pochhammer symbol, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A292159 extends UpperLeftTriangle {

  private final A008284 mPartitions = new A008284();
  private final boolean mImaginary;

  /**
   * Construct the array.
   * @param imaginary select the imaginary rather than real part
   */
  protected A292159(final boolean imaginary) {
    mImaginary = imaginary;
  }

  /** Construct the sequence. */
  public A292159() {
    this(false);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // Selecting j distinct nonnegative parts leaves a partition into at most j parts.
    Z sum = !mImaginary && n == 0 ? Z.ONE : Z.ZERO;
    for (long j = mImaginary ? 1 : 2; j * (j - 1) / 2 <= n; j += 2) {
      final Z count = mPartitions.get(n - j * (j - 1) / 2 + j, j);
      final Z term = count.multiply(Z.valueOf(k).pow(j));
      sum = ((j + 1) & 2) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }
}
