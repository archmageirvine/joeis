package irvine.oeis.a381;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005891;

/**
 * A381043 Centered pentagonal numbers which are squarefree semiprimes.
 * @author Gregory Morse
 */
public class A381043 extends FilterSequence {

  /** Construct the sequence. */
  public A381043() {
    super(1, new A005891(), k -> Predicates.SEMIPRIME.is(k) && !k.isSquare());
  }
}
