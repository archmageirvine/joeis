package irvine.oeis.a155;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A155143 Primes p such that p-+2, p-+4, p-+6 are squarefree.
 * @author Gregory Morse
 */
public class A155143 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A155143() {
    super(1, p -> {
      for (int j = 2; j <= 6; j += 2) {
        if (!Predicates.SQUARE_FREE.is(p.add(j)) || !Predicates.SQUARE_FREE.is(p.subtract(j))) {
          return false;
        }
      }
      return true;
    });
  }
}
