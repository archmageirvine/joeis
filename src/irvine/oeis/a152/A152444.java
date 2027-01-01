package irvine.oeis.a152;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;

/**
 * A152444 n is included if the largest proper divisor of n that is coprime to d(n) is a composite, where d(n) is the total number of divisors of n.
 * @author Gregory Morse
 */
public class A152444 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A152444() {
    super(1, 2, new A152443(), FilterSequence.COMPOSITE);
  }
}
