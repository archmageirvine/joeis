package irvine.oeis.a299;

import irvine.oeis.DifferenceSequence;

/**
 * A299479 Number of toothpicks added at n-th stage to the structure of the cellular automaton of A299478.
 * @author Gregory Morse
 */
public class A299479 extends DifferenceSequence {

  /** Construct the sequence. */
  public A299479() {
    super(1, new A299478());
  }
}
