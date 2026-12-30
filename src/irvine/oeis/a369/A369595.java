package irvine.oeis.a369;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A369595 Array read by downward antidiagonals: A(n,k) = A(n-1,k+2) + Sum_{j=0..k} binomial(k,j)*A(n-1,j) with A(0,k) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A369595 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A369595() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : get(n - 1, k + 2).add(Integers.SINGLETON.sum(0, k, j -> Binomial.binomial(k, j).multiply(get(n - 1, j))));
      }
    });
  }
}
