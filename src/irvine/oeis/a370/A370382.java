package irvine.oeis.a370;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A370382 Array read by downward antidiagonals: A(n,k) = A(n-1,k+1) + (k+1)*Sum_{j=0..k} binomial(k, j)*A(n-1,j) with A(0,k) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A370382 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A370382() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : get(n - 1, k + 1).add(Integers.SINGLETON.sum(0, k, j -> Binomial.binomial(k, j).multiply(get(n - 1, j))).multiply(k + 1));
      }
    });
  }
}
