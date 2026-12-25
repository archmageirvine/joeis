package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.triangle.FibonacciConvolution;

/**
 * A089114 Sign twisted convoluted convolved Fibonacci numbers H_7^(r).
 * @author Gregory Morse
 */
public class A089114 extends Sequence1 {
  private final FibonacciConvolution mTable = new FibonacciConvolution(true);
  private int mN = 0;

  @Override
  public Z next() {
    return mTable.coefficient(++mN, 7);
  }
}
