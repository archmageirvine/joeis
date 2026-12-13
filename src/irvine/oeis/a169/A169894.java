package irvine.oeis.a169;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.base.CarrylessDigitArithmetic;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A169894 Table of carryless sums i + j, i&gt;=0, j&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A169894 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A169894() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return CarrylessDigitArithmetic.add(10, Z.valueOf(n), Z.valueOf(k));
      }
    });
  }
}
