package irvine.oeis.a246;

import irvine.oeis.ca.AlternatingBackgroundFiveNeighbor2DAutomaton;

/**
 * A246329 Total number of ON cells at stage 2n of two-dimensional 5-neighbor outer totalistic cellular automaton defined by "Rule 461".
 * @author Gregory Morse
 */
public class A246329 extends AlternatingBackgroundFiveNeighbor2DAutomaton {

  /** Construct the sequence. */
  public A246329() {
    super(0, 461, true);
  }
}
