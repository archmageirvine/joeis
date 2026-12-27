package irvine.oeis.a196;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a014.A014556;

/**
 * A196230 Euler primes: values of x^2 - x + k for x = 1..k-1, where k is one of Euler's "lucky" numbers 2, 3, 5, 11, 17, 41.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A196230 extends FiniteSequence {

  /** Construct the sequence. */
  public A196230() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> primes = new TreeSet<>();
    for (final Z k : new A014556().getInitTerms()) {
      for (long x = 1; x < k.longValueExact(); ++x) {
        primes.add(k.add(x * (x - 1)));
      }
    }
    primes.forEach(this::add);
  }
}
