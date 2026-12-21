package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A104445 Triangular matrix T, read by rows, that satisfies: SHIFT_LEFT_UP(T) = T^2 - T + I, or, equivalently: T(n+1,k+1) = [T^2](n,k) - T(n,k) + [T^0](n,k) for n&gt;=k&gt;=0, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A104445 extends CompletedRowTriangle {

  private final int mPower;

  /**
   * Construct the triangle.
   * @param power exponent in the shift relation
   */
  protected A104445(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A104445() {
    this(2);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[0] = Z.ONE;
    if (n > 0) {
      final Z[] a = UnitTriangularMatrix.powerRow(this::get, n - 1, mPower);
      final Z[] b = UnitTriangularMatrix.powerRow(this::get, n - 1, mPower - 1);
      for (int k = 1; k < n; ++k) {
        row[k] = a[k - 1].subtract(b[k - 1]);
      }
      row[n] = Z.ONE;
    }
    return row;
  }
}
