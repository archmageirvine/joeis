package irvine.oeis.a225;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001220;

/**
 * A225226 Odd primes p or q with the properties that max(p,q) is Wieferich prime 1093 or 3511 and that binomial(p*q-1,(p*q-1)/2) == binomial(p-1,(p-1)/2)*binomial(q-1,(q-1)/2) (mod (p*q)^2).
 * @author Georg Fischer, Gregory Morse
 */
public class A225226 extends FiniteSequence {

  /** Construct the sequence. */
  public A225226() {
    super(1, FINITE, new Z[0]);
    // For p < q, expand the central binomial as a signed product of
    // (1-pq/k) modulo p^2, taking multiples of p out first. The remaining
    // terms require (q-1)*H_{(p-1)/2} = 0 mod p. By Eisenstein's congruence
    // this means p divides q-1 or p is Wieferich. The condition mod q^2
    // holds automatically because q is Wieferich.
    final A001220 wieferich = new A001220();
    final TreeSet<Z> primes = new TreeSet<>();
    for (int k = 0; k < 2; ++k) {
      final Z q = wieferich.next();
      primes.add(q);
      for (final Z p : Jaguar.factor(q.subtract(1)).toZArray()) {
        if (p.isOdd()) {
          primes.add(p);
        }
      }
    }
    for (final Z p : primes) {
      add(p);
    }
  }
}
