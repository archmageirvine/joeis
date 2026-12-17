package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A300895 L.g.f.: log(Product_{k&gt;=2} (1 + x^Fibonacci(k))) = Sum_{n&gt;=1} a(n)*x^n/n.
 * @author Gregory Morse
 */
public class A300895 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 2; ; ++k) {
      final Z f = Functions.FIBONACCI.z(k);
      if (f.compareTo(mN) > 0) {
        return sum;
      }
      if (mN % f.longValue() == 0) {
        sum = ((mN / f.longValue()) & 1) == 1 ? sum.add(f) : sum.subtract(f);
      }
    }
  }
}
