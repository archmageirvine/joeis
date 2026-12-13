package irvine.oeis.a325;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.base.CarrylessDigitArithmetic;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A325820 Multiplication table for carryless product i X j in base 3 for i &gt;= 0 and j &gt;= 0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A325820 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A325820() {
    this(0);
  }

  /**
   * Choose the first row and column.
   * @param offset first row, column and sequence index
   */
  protected A325820(final int offset) {
    super(offset, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return CarrylessDigitArithmetic.multiply(3, Z.valueOf(n), k);
      }
    });
  }
}
