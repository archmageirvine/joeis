package irvine.oeis.a361;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.base.CarrylessDigitArithmetic;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A361390 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) is carryless n^k base 10.
 * @author Gregory Morse
 */
public class A361390 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A361390() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return CarrylessDigitArithmetic.decimalPower(Z.valueOf(n), k);
      }
    });
  }
}
