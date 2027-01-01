package irvine.oeis.a254;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A254748 Numbers without superdivisors: numbers n such that n/k + n fails to divide at least one of (n/k)^(n/k) + n, (n/k)^n + n/k or n^(n/k) + n/k for any divisor k of n.
 * @author Gregory Morse
 */
public class A254748 extends FilterSequence {

  /** Construct the sequence. */
  public A254748() {
    super(1, new A000027(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        final Z m = n.add(d);
        if (d.modPow(d, m).equals(d) && d.modPow(n, m).equals(n) && n.modPow(d, m).equals(n)) {
          return false;
        }
      }
      return true;
    });
  }
}
