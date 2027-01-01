package irvine.oeis.a094;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A094563 Triple products of Fibonacci numbers: F(i)*F(j)*F(k), 2 &lt;= i &lt;= j &lt;= k.
 * @author Gregory Morse
 */
public class A094563 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mN = 1;

  @Override
  public Z next() {
    while (mPending.isEmpty() || mPending.first().compareTo(Functions.FIBONACCI.z(mN + 1)) >= 0) {
      final Z fn = Functions.FIBONACCI.z(++mN);
      for (int j = 2; j <= mN; ++j) {
        final Z prod = fn.multiply(Functions.FIBONACCI.z(j));
        for (int i = 2; i <= j; ++i) {
          mPending.add(prod.multiply(Functions.FIBONACCI.z(i)));
        }
      }
    }
    return mPending.pollFirst();
  }
}
