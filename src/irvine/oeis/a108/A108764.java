package irvine.oeis.a108;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002267;

/**
 * A108764 Products of exactly two supersingular primes (A002267).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A108764 extends FiniteSequence {

  /** Construct the sequence. */
  public A108764() {
    super(1, FINITE, new Z[0]);
    final Z[] primes = new A002267().getInitTerms();
    final TreeSet<Z> products = new TreeSet<>();
    for (int i = 0; i < primes.length; ++i) {
      for (int j = 0; j <= i; ++j) {
        products.add(primes[i].multiply(primes[j]));
      }
    }
    products.forEach(this::add);
  }
}
