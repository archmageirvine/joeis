package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A111820 Triangle P, read by rows, that satisfies [P^5](n,k) = P(n+1,k+1) for n&gt;=k&gt;=0, also [P^(5*m)](n,k) = [P^m](n+1,k+1) for all m, where [P^m](n,k) denotes the element at row n, column k, of the matrix power m of P, with P(0,k)=1 and P(k,k)=1 for all k&gt;=0.
 * @author Gregory Morse
 */
public class A111820 extends CompletedRowTriangle {

  private final int mPower;
  private final int mColumn;

  protected A111820(final int power, final int column) {
    mPower = power;
    mColumn = column;
  }

  /** Construct the sequence. */
  public A111820() {
    this(5, 0);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    if (n > 0) {
      System.arraycopy(UnitTriangularMatrix.powerRow(this::get, n - 1, mPower), 0, row, 1, n);
    }
    row[0] = mColumn == 0 || n < mColumn ? Z.ONE : row[mColumn];
    return row;
  }
}
