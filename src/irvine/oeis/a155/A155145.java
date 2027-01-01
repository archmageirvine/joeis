package irvine.oeis.a155;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A155145 Primes p such that p-+1, p-+3, p-+5 are not squarefree.
 * @author Gregory Morse
 */
public class A155145 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A155145() {
    super(1, p -> {
      for (int j = 1; j <= 6; j += 2) {
        if (Predicates.SQUARE_FREE.is(p.add(j)) || Predicates.SQUARE_FREE.is(p.subtract(j))) {
          return false;
        }
      }
      return true;
    });
  }
}
