package irvine.oeis.a246;

import irvine.oeis.ca.AlternatingBackgroundFiveNeighbor2DAutomaton;

/**
 * A246333 a(n) = if n is even, number of ON cells at stage n of two-dimensional 5-neighbor outer totalistic cellular automaton defined by "Rule 493" or if n is odd, number of OFF cells.
 * @author Gregory Morse
 */
public class A246333 extends AlternatingBackgroundFiveNeighbor2DAutomaton {

  /** Construct the sequence. */
  public A246333() {
    super(0, 493, false);
  }
}
