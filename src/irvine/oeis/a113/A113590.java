package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A113590 Least multiple of prime(n) containing only prime digits (2,3,5,7).
 * @author Gregory Morse
 */
public class A113590 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A113590() {
    super(1, Mode.ANY, 0b0010101100, false);
  }

  @Override
  protected int modulus(final int n) {
    return Functions.PRIME.i(n);
  }
}
