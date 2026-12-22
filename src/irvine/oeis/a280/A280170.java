package irvine.oeis.a280;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A280170 Primes p such that both 2^(p-1) - 1 and 2^(p+1) - 1 are not squarefree.
 * @author Gregory Morse
 */
public class A280170 extends FilterSequence {

  /** Construct the sequence. */
  public A280170() {
    super(1, new A000040(), n ->
      (!Predicates.SQUARE_FREE.is(Z.valueOf(2).pow(n.subtract(1))
        .subtract(1))) && (!Predicates.SQUARE_FREE.is(Z.valueOf(2).pow(n.add(1)).subtract(1))));
  }
}
