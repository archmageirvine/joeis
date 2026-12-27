package irvine.oeis.a361;

import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A361974 (1,2)-block array, B(1,2), of the natural number array (A000027), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A361974 extends LambdaTriangle {

  protected A361974(final int rows, final int cols, final BiFunction<Long, Long, Z> array) {
    super(1, (n, k) -> {
      Z sum = Z.ZERO;
      for (int i = 1; i <= rows; ++i) {
        for (int j = 1; j <= cols; ++j) {
          sum = sum.add(array.apply((long) rows * k + i, (long) cols * (n - k) + j));
        }
      }
      return sum;
    });
  }

  protected A361974(final int rows, final int cols) {
    this(rows, cols, (i, j) -> Z.valueOf(i + j - 2).multiply(i + j - 1).divide2().add(i));
  }

  /** Construct the sequence. */
  public A361974() {
    this(1, 2);
  }
}
