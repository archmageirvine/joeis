package irvine.oeis.a139;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A139718 A number n is included if |k - n/k| divides n for at least one divisor k of n.
 * @author Gregory Morse
 */
public class A139718 extends FilterSequence {

  /** Construct the sequence. */
  public A139718() {
    super(1, new A000027(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        final Z diff = n.divide(d).subtract(d).abs();
        if (!diff.isZero() && n.mod(diff).isZero()) {
          return true;
        }
      }
      return false;
    });
  }
}
