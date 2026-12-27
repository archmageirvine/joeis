package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A256886 Smallest multiple of prime(n) whose digits sum is divisible by prime(n).
 * @author Gregory Morse
 */
public class A256886 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A256886() {
    super(1, Mode.MOD_SUM);
  }

  @Override
  protected int modulus(final int n) {
    return Functions.PRIME.i(n);
  }
}
