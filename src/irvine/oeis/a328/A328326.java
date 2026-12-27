package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A328326 Least multiple of n that contains only the distinct digits of n and n+1, with each of those digits appearing at least once.
 * @author Gregory Morse
 */
public class A328326 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A328326() {
    super(1, Mode.ALL_ALLOWED);
  }

  @Override
  protected int allowed(final int n) {
    return Functions.SYNDROME.i(n) | Functions.SYNDROME.i(n + 1L);
  }
}
