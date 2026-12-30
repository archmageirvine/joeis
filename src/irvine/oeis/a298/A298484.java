package irvine.oeis.a298;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A298484 Square array A(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where A(n,k) is defined by the following: A(1,k) = k and A(n,k) = A(n-1,k)*(A(n-1,k)+1) for n &gt; 1.
 * @author Gregory Morse
 */
public class A298484 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A298484() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 1 ? Z.valueOf(k) : get(n - 1, k).multiply(get(n - 1, k).add(1));
      }
    });
  }
}
