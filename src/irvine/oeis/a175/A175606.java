package irvine.oeis.a175;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A175606 Primes p of the form 4*k+3 such that p+2 is prime and p-1 is nonsquarefree.
 * @author Gregory Morse
 */
public class A175606 extends FilterSequence {

  /** Construct the sequence. */
  public A175606() {
    super(1, new A000040(), n -> n.mod(4) == 3 && n.add(2).isProbablePrime() && !Predicates.SQUARE_FREE.is(n.subtract(1)));
  }
}
