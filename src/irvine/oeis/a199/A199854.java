package irvine.oeis.a199;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A199854 Primes of the form 1 + m^2 + n^2 with gcd(m,n)=1.
 * @author Gregory Morse
 */
public class A199854 extends FilterSequence {

  /** Construct the sequence. */
  public A199854() {
    super(1, new A000040(), n -> {
      if (n.mod(4) != 3) {
        return false;
      }
      for (final Z p : Jaguar.factor(n.subtract(1)).toZArray()) {
        if (p.mod(4) == 3) {
          return false;
        }
      }
      return true;
    });
  }
}
