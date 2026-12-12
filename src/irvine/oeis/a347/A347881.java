package irvine.oeis.a347;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A347881 Odd numbers k for which A003415(sigma(k^2)) &gt; k^2, where A003415 is the arithmetic derivative.
 * @author Gregory Morse
 */
public class A347881 extends FilterSequence {

  /** Construct the sequence. */
  public A347881() {
    this(1);
  }

  /**
   * Construct the sequence, optionally imposing a divisibility condition on the excess.
   * @param divisor required divisor of the excess
   */
  protected A347881(final long divisor) {
    super(1, new A005408(), k -> qualifies(k, divisor));
  }

  private static boolean qualifies(final Z k, final long divisor) {
    final FactorSequence fs = Jaguar.factor(k);
    Z sigma = Z.ONE;
    for (final Z p : fs.toZArray()) {
      sigma = sigma.multiply(p.pow(2L * fs.getExponent(p) + 1).subtract(1).divide(p.subtract(1)));
    }
    final Z excess = Functions.ARD.z(sigma).subtract(k.square());
    return excess.signum() > 0 && excess.mod(divisor) == 0;
  }
}
