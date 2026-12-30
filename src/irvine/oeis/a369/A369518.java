package irvine.oeis.a369;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A369518 Array read by downward antidiagonals: A(n,k) = Sum_{j=0..k + (k mod 3) + 1} A(n-1,j) with A(0,k) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A369518 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A369518() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : Integers.SINGLETON.sum(0, k + k % 3 + 1, j -> get(n - 1, j));
      }
    });
  }
}
