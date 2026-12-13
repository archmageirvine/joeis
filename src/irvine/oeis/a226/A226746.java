package irvine.oeis.a226;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A226746 Numbers n such that x^2 = 1 has more than two solutions in the Gaussian integers modulo n.
 * @author Gregory Morse
 */
public class A226746 extends FilterSequence {

  /** Construct the sequence. */
  public A226746() {
    super(1, new A000027(), n -> {
      final Z[] primes = Jaguar.factor(n).toZArray();
      return primes.length >= 2 || primes.length == 1 && (n.mod(4) == 0 || primes[0].mod(4) == 1);
    });
  }
}
