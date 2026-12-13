package irvine.oeis.a335;

import irvine.oeis.FilterSequence;
import irvine.oeis.HexagonalPrimeNeighbors;
import irvine.oeis.a000.A000040;

/**
 * A335916 Isolated primes in the hexagonal spiral of the nonnegative integers.
 * @author Gregory Morse
 */
public class A335916 extends FilterSequence {

  /** Construct the sequence. */
  public A335916() {
    super(new A000040(), p -> HexagonalPrimeNeighbors.allComposite(p.longValueExact(), 0, 1));
  }
}
