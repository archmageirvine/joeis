package irvine.oeis.a400;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A400260 Square array read by falling antidiagonals: A(n,k) = the (k+1)-th least significant digit of arithmetic derivative of n when it is read in primorial base, A049345.
 * @author Gregory Morse
 */
public class A400260 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A400260() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return PrimorialDigitArithmetic.digit(Functions.ARD.z(n), k);
      }
    });
  }
}
