package irvine.oeis.a099;

import irvine.math.z.Z;

/**
 * A099305 Number of solutions of the equation (n+k)' = n' + k', with 1 &lt;= k &lt;= 2n, where n' denotes the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A099305 extends A099304 {

  private int mN = 0;

  @Override
  public Z next() {
    final long d = derivative(++mN);
    int count = 0;
    for (int k = 1; k <= 2 * mN; ++k) {
      if (derivative(mN + k) == d + derivative(k)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
