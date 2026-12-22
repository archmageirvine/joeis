package irvine.oeis.a246;

import irvine.oeis.ca.AlternatingBackgroundFiveNeighbor2DAutomaton;

/**
 * A246332 a(n) = if n is even, number of ON cells at stage n of two-dimensional 5-neighbor outer totalistic cellular automaton defined by "Rule 461" or if n is odd, number of OFF cells.
 * @author Gregory Morse
 */
public class A246332 extends AlternatingBackgroundFiveNeighbor2DAutomaton {

  /** Construct the sequence. */
  public A246332() {
    super(0, 461, false);
  }
}
