package irvine.oeis.a306;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.JacobiThetaProductSequence;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A306518 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of Product_{d|k} theta_3(q^d).
 * Product_{d|k} theta_3(q^d).
 * @author Gregory Morse
 */
public class A306518 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A306518() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return JacobiThetaProductSequence.divisorProduct(n, k + 1);
      }
    });
  }
}
