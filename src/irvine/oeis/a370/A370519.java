package irvine.oeis.a370;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002061;

/**
 * A370519 Intersection of A002061 and A016105.
 * @author Gregory Morse
 */
public class A370519 extends FilterSequence {

  private static boolean accept(final Z n) {
    if (n.mod(4) != 1) {
      return false;
    }
    final Z[] primes = Jaguar.factor(n).toZArray();
    return primes.length == 2 && primes[0].mod(4) == 3 && primes[0].multiply(primes[1]).equals(n);
  }

  /** Construct the sequence. */
  public A370519() {
    super(1, new A002061().skip(2), A370519::accept);
  }
}
