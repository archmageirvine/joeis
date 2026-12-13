package irvine.oeis.a389;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.base.CarrylessDigitArithmetic;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A389424 Array read by antidiagonals: T(n,k) is the carryless sum of n + n in base k, n &gt;=0, k &gt;= 2.
 * @author Gregory Morse
 */
public class A389424 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A389424() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return CarrylessDigitArithmetic.add(k + 2, Z.valueOf(n), Z.valueOf(n));
      }
    });
  }
}
