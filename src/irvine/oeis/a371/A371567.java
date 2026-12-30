package irvine.oeis.a371;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A371567 Array read by downward antidiagonals: A(n,k) = A(n-1,k+1) + (k+1)*Sum_{j=0..k} A(n-1,j) with A(0,k) = k+1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A371567 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A371567() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.valueOf(k + 1) : get(n - 1, k + 1).add(Integers.SINGLETON.sum(0, k, j -> get(n - 1, j)).multiply(k + 1));
      }
    });
  }
}
