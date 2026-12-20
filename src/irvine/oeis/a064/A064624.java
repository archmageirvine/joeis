package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A064624 Generalization of the Genocchi numbers given by the Gandhi polynomials A(n+1,r) = r^3 A(n, r + 1) - (r - 1)^3 A(n, r); A(1,r) = r^3 - (r-1)^3.
 * @author Sean A. Irvine
 */
public class A064624 extends Sequence0 {

  private final int mPower;
  private Z[] mRow = new Z[0];

  protected A064624(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A064624() {
    this(3);
  }

  @Override
  public Z next() {
    // The k-th summand gains a factor k^p*x/(1+k^p*x).
    final Z[] row = new Z[mRow.length + 1];
    row[0] = mRow.length == 0 ? Z.ONE : Z.ZERO;
    Z sum = row[0];
    for (int k = 1; k < row.length; ++k) {
      final Z same = k < mRow.length ? mRow[k] : Z.ZERO;
      row[k] = mRow[k - 1].subtract(same).multiply(Z.valueOf(k).pow(mPower));
      sum = sum.add(row[k]);
    }
    mRow = row;
    return sum;
  }
}
