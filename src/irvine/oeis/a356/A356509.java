package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A356509 (Negated) Decimal expansion of value of absolute zero in degrees Fahrenheit.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A356509 extends FiniteSequence {

  /** Construct the sequence. */
  public A356509() {
    super(3, FINITE, new int[0]);
    final A356381 celsius = new A356381();
    int c = 0;
    Z digit;
    while ((digit = celsius.next()) != null) {
      c = 10 * c + digit.intValueExact();
    }
    // Both temperatures are negated and measured in hundredths of a degree.
    for (final char d : Integer.toString(9 * c / 5 - 3200).toCharArray()) {
      add(Z.valueOf(d - '0'));
    }
  }
}
