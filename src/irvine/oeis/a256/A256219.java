package irvine.oeis.a256;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a121.A121216;

/**
 * A256219 Indices of prime terms in A121216.
 * @author Gregory Morse
 */
public class A256219 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256219() {
    super(1, 1, new A121216(), FilterSequence.PRIME);
  }
}
