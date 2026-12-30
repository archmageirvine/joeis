package irvine.oeis.a370;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A370381 Array read by downward antidiagonals: A(n,k) = Sum_{j=0..k+1} binomial(k+2, j+1)*A(n-1,j) with A(0,k) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A370381 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A370381() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : Integers.SINGLETON.sum(0, k + 1, j -> Binomial.binomial(k + 2, j + 1).multiply(get(n - 1, j)));
      }
    });
  }
}
