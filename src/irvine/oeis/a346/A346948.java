package irvine.oeis.a346;

import irvine.oeis.FilterSequence;
import irvine.oeis.HexagonalPrimeNeighbors;
import irvine.oeis.a000.A000040;

/**
 * A346948 Isolated single primes enclosed by six composites on hexagonal spiral board of odd numbers.
 * @author Gregory Morse
 */
public class A346948 extends FilterSequence {

  /** Construct the sequence. */
  public A346948() {
    super(new A000040(), p -> p.isOdd() && HexagonalPrimeNeighbors.allComposite(p.longValueExact() / 2, 1, 2));
  }
}
