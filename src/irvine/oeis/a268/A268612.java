package irvine.oeis.a268;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A268612 Primes p such that p + 2 k, for k = 1..7 are squarefree.
 * @author Gregory Morse
 */
public class A268612 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A268612() {
    super(1, p -> {
      for (int k = 2; k <= 14; k += 2) {
        if (!Predicates.SQUARE_FREE.is(p.add(k))) {
          return false;
        }
      }
      return true;
    });
  }
}
