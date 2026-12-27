package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.a005.A005043;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A397601 Triangle read by rows: T(n, k) = T(n, k+1) + T(n-1, k) with initial values T(n, n) = A005043(n).
 * @author Gregory Morse
 */
public class A397601 extends CompletedRowTriangle {

  private final A005043 mRiordan = new A005043();
  private final int mPower;
  private final int mSign;

  protected A397601(final int power, final int sign) {
    mPower = power;
    mSign = sign;
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = mRiordan.next().pow(mPower);
    for (int k = n - 1; k >= 0; --k) {
      row[k] = row[k + 1].add(get(n - 1, k).multiply(mSign));
    }
    return row;
  }

  /** Construct the sequence. */
  public A397601() {
    this(1, 1);
  }
}
