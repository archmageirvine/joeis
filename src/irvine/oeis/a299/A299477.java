package irvine.oeis.a299;

import irvine.oeis.DifferenceSequence;

/**
 * A299477 Number of toothpicks added at n-th stage to the structure of the cellular automaton of A299476.
 * @author Gregory Morse
 */
public class A299477 extends DifferenceSequence {

  /** Construct the sequence. */
  public A299477() {
    super(1, new A299476());
  }
}
