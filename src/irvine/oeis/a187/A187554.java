package irvine.oeis.a187;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A187554 Odd nonprimes n such that n+d+1 is prime for all divisors d of n.
 * @author Gregory Morse
 */
public class A187554 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A187554() {
    super(1, 1, 2, n -> {
      final Z m = Z.valueOf(n);
      if (!m.add(2).isProbablePrime() || !m.multiply2().add(1).isProbablePrime() || m.isProbablePrime()) {
        return false;
      }
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && !d.equals(m) && !m.add(d).add(1).isProbablePrime()) {
          return false;
        }
      }
      return true;
    });
  }
}
