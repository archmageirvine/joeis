package irvine.oeis.a282;

import irvine.oeis.PrependSequence;
import irvine.oeis.ThreeParameterFormSequence;
import irvine.oeis.a051.A051674;

/**
 * A282771 Integers that are one third of their arithmetic derivatives.
 * @author Gregory Morse
 */
public class A282771 extends PrependSequence {

  private static final A051674 PRIME_POWERS = new A051674();

  /** Construct the sequence. */
  public A282771() {
    super(1, new ThreeParameterFormSequence(1, 1, 1, 1, (a, b, c) ->
      a <= b && b <= c ? PRIME_POWERS.a(a).multiply(PRIME_POWERS.a(b)).multiply(PRIME_POWERS.a(c)) : null), 0);
  }
}
