package irvine.oeis.a383;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A383410 Array read by downward antidiagonals: A(n,k) = Sum_{i=0..n-1} Sum_{j=0..k+1} binomial(n-1,i)*binomial(k+1,j)*A(i,j) with A(0,k) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A383410 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A383410() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : Integers.SINGLETON.sum(0, n - 1, i -> Binomial.binomial(n - 1, i).multiply(Integers.SINGLETON.sum(0, k + 1, j -> Binomial.binomial(k + 1, j).multiply(get(i, j)))));
      }
    });
  }
}
