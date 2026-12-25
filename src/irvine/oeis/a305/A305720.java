package irvine.oeis.a305;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A305720 Square array T(n, k) read by antidiagonals, n &gt; 0 and k &gt; 0; for any prime number p, the p-adic valuation of T(n, k) is the product of the p-adic valuations of n and of k.
 * @author Gregory Morse
 */
public class A305720 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A305720() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        final FactorSequence fn = Jaguar.factor(n);
        final FactorSequence fk = Jaguar.factor(k);
        Z result = Z.ONE;
        for (final Z p : fn.toZArray()) {
          result = result.multiply(p.pow((long) fn.getExponent(p) * fk.getExponent(p)));
        }
        return result;
      }
    });
  }
}
