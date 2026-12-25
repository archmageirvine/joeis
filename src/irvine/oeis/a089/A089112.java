package irvine.oeis.a089;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;
import irvine.oeis.triangle.FibonacciConvolution;

/**
 * A089112 Square array T(r,j) (r &gt;= 1, j &gt;= 1) read by antidiagonals, where T(r,j) is the sign twisted convoluted convolved Fibonacci number H_j^(r) (see the Moree paper).
 * @author Gregory Morse
 */
public class A089112 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A089112() {
    super(1, new MemoryFunctionInt2<>() {
      private final FibonacciConvolution mTable = new FibonacciConvolution(true);

      @Override
      protected Z compute(final int n, final int k) {
        return mTable.coefficient(k, n);
      }
    });
  }
}
