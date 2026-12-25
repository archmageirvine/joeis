package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A096812 Forwards row convergent of triangle A096811, in which A096811(n,k) equals the k-th term of the convolution of the two prior rows indexed by (n-k) and (k-2).
 * @author Gregory Morse
 */
public class A096812 extends Sequence0 {
  private final A096811 mTriangle = new A096811();
  private final List<Z> mValues = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z value = Z.ONE;
    if (mN > 1) {
      value = Z.ZERO;
      final int row = mN - 2;
      for (int k = 0; k <= row; ++k) {
        mTriangle.next();
      }
      for (int k = 0; k <= row; ++k) {
        value = value.add(mTriangle.get(row, row - k).multiply(mValues.get(k + 1)));
      }
    }
    mValues.add(value);
    return value;
  }
}
