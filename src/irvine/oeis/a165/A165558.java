package irvine.oeis.a165;

import irvine.oeis.PrependSequence;
import irvine.oeis.TwoParameterFormSequence;
import irvine.oeis.a051.A051674;

/**
 * A165558 Integers that are half of their arithmetic derivatives.
 * @author Gregory Morse
 */
public class A165558 extends PrependSequence {

  private static final A051674 PRIME_POWERS = new A051674();

  /** Construct the sequence. */
  public A165558() {
    super(1, new TwoParameterFormSequence(1, 1, 1, (a, b) -> a <= b ? PRIME_POWERS.a(a).multiply(PRIME_POWERS.a(b)) : null), 0);
  }
}
