package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.triangle.RowSumSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A337510 a(n) = Sum_{k=0..n} T(n,k) where T(n,k) = (T(n-1, k-1) + T(n-1,k))^2.
 * @author Gregory Morse
 */
public class A337510 extends RowSumSequence {

  /** Construct the sequence. */
  public A337510() {
    super(0, new Triangle() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, k)).square();
      }
    });
  }
}
