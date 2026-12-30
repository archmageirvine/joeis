package irvine.oeis.a330;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A330408 Table of A(n,k) read by antidiagonals, where A(1,k)=k; A(n,k) is the least multiple of n &gt;= A(n-1,k).
 * @author Gregory Morse
 */
public class A330408 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A330408() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 1 ? Z.valueOf(k) : get(n - 1, k).add(n - 1).divide(n).multiply(n);
      }
    });
  }
}
