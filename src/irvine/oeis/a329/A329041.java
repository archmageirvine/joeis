package irvine.oeis.a329;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A329041 Product of radices at which a primorial digit sum overflows, read by antidiagonals.
 * @author Gregory Morse
 */
public class A329041 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A329041() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return PrimorialDigitArithmetic.carryProduct(Z.valueOf(n), Z.valueOf(k));
      }
    });
  }
}
