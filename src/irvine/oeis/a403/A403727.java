package irvine.oeis.a403;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A403727 Number of fixed points of the radius-2 majority cellular automaton on a ring of n cells.
 * @author Gregory Morse
 */
public class A403727 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A403727() {
    super(1, "0,2,0,-6,4,0,6,0,-8", "1,-2,0,2,-1,0,-1,0,1");
  }
}
