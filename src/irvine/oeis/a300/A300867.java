package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A300867 a(n) is the least positive k such that k * n is a Fibbinary number (A003714).
 * @author Gregory Morse
 */
public class A300867 extends LambdaSequence {

  /** Construct the sequence. */
  public A300867() {
    super(0, n -> {
      // Only odd multipliers need testing: halving an even product preserves the property.
      for (Z k = Z.ONE; ; k = k.add(2)) {
        final Z m = k.multiply(n);
        if (m.and(m.divide2()).isZero()) {
          return k;
        }
      }
    });
  }
}
