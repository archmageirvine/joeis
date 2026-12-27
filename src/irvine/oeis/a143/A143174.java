package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A143174 a(1)=1. a(n) = smallest positive multiple of n such that |a(n)-a(n-1)| is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A143174 extends FiniteSequence {

  /** Construct the sequence. */
  public A143174() {
    super(1, FINITE, new Z[0]);
    long prev = 1;
    add(Z.ONE);
    for (long n = 2; ; ++n) {
      final long g = Functions.GCD.l(prev, n);
      long t = n;
      while (!Z.valueOf(Math.abs(t - prev)).isPrime()) {
        // If g > 1, the difference can only be prime when equal to g.
        if (g > 1 && t >= prev + g) {
          return;
        }
        t += n;
      }
      add(Z.valueOf(t));
      prev = t;
    }
  }
}
